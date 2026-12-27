package com.example.bridge.bidding.Tools;

import com.example.bridge.bidding.Constraints.Aces;
import com.example.bridge.bidding.Constraints.AgreedStrain;
import com.example.bridge.bidding.Constraints.Balanced;
import com.example.bridge.bidding.Constraints.BetterMinor;
import com.example.bridge.bidding.Constraints.BetterSuit;
import com.example.bridge.bidding.Constraints.BidHistory;
import com.example.bridge.bidding.Constraints.Break;
import com.example.bridge.bidding.Constraints.Flat;
import com.example.bridge.bidding.Constraints.HasQuality;
import com.example.bridge.bidding.Constraints.HasQueen;
import com.example.bridge.bidding.Constraints.HasShortness;
import com.example.bridge.bidding.Constraints.HasShownSuit;
import com.example.bridge.bidding.Constraints.IsCueBid;
import com.example.bridge.bidding.Constraints.JumpBid;
import com.example.bridge.bidding.Constraints.KeyCards;
import com.example.bridge.bidding.Constraints.Kings;
import com.example.bridge.bidding.Constraints.LogID;
import com.example.bridge.bidding.Constraints.LongestSuit;
import com.example.bridge.bidding.Constraints.Losers;
import com.example.bridge.bidding.Constraints.NewSuit;
import com.example.bridge.bidding.Constraints.OppsStopped;
import com.example.bridge.bidding.Constraints.PairAces;
import com.example.bridge.bidding.Constraints.PairKeyCards;
import com.example.bridge.bidding.Constraints.PairKings;
import com.example.bridge.bidding.Constraints.PairMaxShape;
import com.example.bridge.bidding.Constraints.PairMinShape;
import com.example.bridge.bidding.Constraints.PairPoints;
import com.example.bridge.bidding.Constraints.PassedHand;
import com.example.bridge.bidding.Constraints.PassIn4thSeat;
import com.example.bridge.bidding.Constraints.Points;
import com.example.bridge.bidding.Constraints.PositionProxy;
import com.example.bridge.bidding.Constraints.ReverseShape;
import com.example.bridge.bidding.Constraints.RuleOf17;
import com.example.bridge.bidding.Constraints.RuleOf9;
import com.example.bridge.bidding.Constraints.SetTrumpSuit;
import com.example.bridge.bidding.Constraints.Shape;
import com.example.bridge.bidding.Constraints.Shape4333;
import com.example.bridge.bidding.Constraints.Shape4441;
import com.example.bridge.bidding.Constraints.Shape5422;
import com.example.bridge.bidding.Constraints.Shape5431;
import com.example.bridge.bidding.Constraints.Shape6511;
import com.example.bridge.bidding.Constraints.SumPairAcesAndKings;
import com.example.bridge.bidding.Constraints.TakeoutSuit;
import com.example.bridge.bidding.Constraints.TwoSuiter;

import java.util.Arrays;

/**
 * KLASA BAZOWA LICYTACJI.
 * Zawiera narzędzia do budowania reguł (Constraints) używanych przez AI.
 */
public abstract class Bidder {

    // =================================================================================
    // --- SEKCJA 1: KLUCZOWE NARZĘDZIA (Z KOMENTARZAMI) ---
    // =================================================================================

    /**
     * GŁÓWNA METODA: Definiuje odzywkę i warunki jej użycia.
     */
    public static BidRule shows(Call call, Constraint... constraints) {
        return new BidRule(call, constraints);
    }

    /**
     * CECHY ODZYWKI: Ustawia wymuszenia (forcing), uzgodnienie atutu i odpowiedzi partnera.
     */
    public static CallFeatureGroup properties(Call call, PositionCallsFactory partnerBids, boolean forcing1Round, boolean forcingToGame, boolean agreeTrump, Suit trump, String alert, String announce, String convention, StaticConstraint onlyIf) {
        CallFeatureGroup group = new CallFeatureGroup();
        group.getFeatures().add(new CallProperties(call, partnerBids, forcing1Round, forcingToGame, agreeTrump, trump, onlyIf));
        if (alert != null) group.getFeatures().add(alert(call, alert, onlyIf));
        if (announce != null) group.getFeatures().add(announce(call, announce, onlyIf));
        if (convention != null) group.getFeatures().add(convention(call, convention, onlyIf));
        return group;
    }

    /**
     * PUNKTY LICYTACYJNE: HCP + bonus za długość. Podstawowa siła ręki.
     */
    public static HandConstraint points(int min, int max) {
        return new Points.ShowsPoints(null, min, max, Points.PointType.Starting);
    }

    public static HandConstraint points(Range range) {
        return points(range.getMin(), range.getMax());
    }

    /**
     * PUNKTY HONOROWE (HCP): Tylko figury (A=4, K=3, D=2, W=1).
     */
    public static HandConstraint highCardPoints(int min, int max) {
        return new Points.ShowsPoints(null, min, max, Points.PointType.HighCard);
    }

    public static HandConstraint highCardPoints(Range range) {
        return highCardPoints(range.getMin(), range.getMax());
    }

    /**
     * PUNKTY PARY: Suma punktów Twoich i partnera (obiecanych w licytacji).
     */
    public static HandConstraint pairPoints(int min, int max) {
        return new PairPoints.PairShowsPoints(min, max, false);
    }

    public static HandConstraint pairPoints(Range range) {
        return pairPoints(range.getMin(), range.getMax());
    }

    public static HandConstraint pairPoints(Suit suit, int min, int max) {
        return new PairPoints.PairShowsPoints(suit, min, max, false);
    }

    /**
     * ASY (0-4): Sprawdza liczbę asów tylko w Twojej ręce.
     */
    public static Constraint aces(int... count) {
        return new Aces(count);
    }

    /**
     * ASY PARY (0-4): Sprawdza sumę asów w obu rękach partnerów.
     */
    public static Constraint pairAces(int... count) {
        return new PairAces(count);
    }

    /**
     * FIT: Sprawdza czy para ma łącznie min. 8 kart w kolorze.
     */
    public static HandConstraint fit() {
        return new PairMinShape.PairShowsMinShape(8, true, true);
    }

    public static HandConstraint fit(int count) {
        return new PairMinShape.PairShowsMinShape(count, true, true);
    }

    public static HandConstraint fit(Suit suit) {
        return new PairMinShape.PairShowsMinShape(suit, 8, true);
    }

    /**
     * SKŁAD: Liczba kart w licytowanym mianie (np. shape(5,6)).
     */
    public static HandConstraint shape(int min, int max) {
        return new Shape.ShowsShape(null, min, max);
    }

    public static HandConstraint shape(Suit suit, int min, int max) {
        return new Shape.ShowsShape(suit, min, max);
    }

    public static HandConstraint hasMinShape(Suit suit, int min) {
        return new Shape.HasMinShape(suit, min);
    }

    public static HandConstraint hasMinShape(int min) {
        return new Shape.HasMinShape(min);
    }

    public static HandConstraint hasMaxShape(Suit suit, int max) {
        return new Shape.HasMaxShape(suit, max);
    }

    public static HandConstraint hasMaxShape(int max) {
        return new Shape.HasMaxShape(max);
    }

    // =================================================================================
    // --- SEKCJA 2: WSZYSTKIE POZOSTAŁE METODY (KOMPATYBILNOŚĆ) ---
    // =================================================================================

    public static CallFeature alert(Call call, String text, StaticConstraint... constraints) {
        return new CallAnnotation(call, CallAnnotation.AnnotationType.Alert, text, constraints);
    }

    public static CallFeature announce(Call call, String text, StaticConstraint... constraints) {
        return new CallAnnotation(call, CallAnnotation.AnnotationType.Announce, text, constraints);
    }

    public static CallFeature convention(Call call, String text, StaticConstraint... constraints) {
        return new CallAnnotation(call, CallAnnotation.AnnotationType.Convention, text, constraints);
    }

    public static CallFeature convention(String text, StaticConstraint... constraints) {
        return new CallAnnotation(null, CallAnnotation.AnnotationType.Convention, text, constraints);
    }

    public static CallProperties partnerBids(Call call, PositionCallsFactory pcf) {
        return new CallProperties(call, pcf, false, false, false, null);
    }

    public static CallProperties partnerBids(PositionCallsFactory pcf) {
        return new CallProperties(null, pcf, false, false, false, null);
    }

    public static CallProperties partnerBids(CallFeaturesFactory cff) {
        return partnerBids(PositionCalls.fromCallFeaturesFactory(cff));
    }

    public static CallProperties partnerBids(Call call, CallFeaturesFactory cff) {
        return partnerBids(call, PositionCalls.fromCallFeaturesFactory(cff));
    }

    public static HandConstraint transferSuit(Suit targetSuit) {
        return new com.example.bridge.bidding.Constraints.TransferSuit(targetSuit);
    }

    public static CallFeatureGroup properties(Call[] calls, PositionCallsFactory partnerBids, boolean forcing1Round, boolean forcingToGame, boolean agreeTrump, Suit trump, String alert, String announce, String convention, StaticConstraint onlyIf) {
        CallFeatureGroup group = new CallFeatureGroup();
        for (Call call : calls)
            group.getFeatures().add(properties(call, partnerBids, forcing1Round, forcingToGame, agreeTrump, trump, alert, announce, convention, onlyIf));
        return group;
    }

    public static CallFeatureGroup properties(Call call, PositionCallsFactory partnerBids) {
        return properties(call, partnerBids, false, false, false, null, null, null, null, null);
    }

    public static CallFeatureGroup properties(Call call, PositionCallsFactory partnerBids, boolean forcing1Round) {
        return properties(call, partnerBids, forcing1Round, false, false, null, null, null, null, null);
    }

    public static CallFeatureGroup properties(Call call, PositionCallsFactory partnerBids, boolean forcing1Round, String convention) {
        return properties(call, partnerBids, forcing1Round, false, false, null, null, null, convention, null);
    }

    public static CallFeatureGroup properties(Call call, PositionCallsFactory partnerBids, boolean forcing1Round, StaticConstraint onlyIf) {
        return properties(call, partnerBids, forcing1Round, false, false, null, null, null, null, onlyIf);
    }

    public static CallFeatureGroup properties(Call call, PositionCallsFactory partnerBids, boolean forcing1Round, String text, boolean isAnnounce) {
        return properties(call, partnerBids, forcing1Round, false, false, null, null, isAnnounce ? text : null, isAnnounce ? null : text, null);
    }

    public static CallFeatureGroup properties(Call[] calls, PositionCallsFactory partnerBids) {
        return properties(calls, partnerBids, false, false, false, null, null, null, null, null);
    }

    public static CallFeatureGroup properties(Call[] calls, PositionCallsFactory partnerBids, boolean forcing1Round) {
        return properties(calls, partnerBids, forcing1Round, false, false, null, null, null, null, null);
    }

    public static CallFeatureGroup properties(Call[] calls, boolean forcing1Round, StaticConstraint onlyIf) {
        return properties(calls, null, forcing1Round, false, false, null, null, null, null, onlyIf);
    }

    public static CallFeatureGroup propertiesForcingToGame(Call[] calls, PositionCallsFactory partnerBids, boolean forcingToGame) {
        return properties(calls, partnerBids, false, forcingToGame, false, null, null, null, null, null);
    }

    public static CallFeatureGroup propertiesForcingToGame(Call[] calls, boolean forcingToGame, StaticConstraint onlyIf) {
        return properties(calls, null, false, forcingToGame, false, null, null, null, null, onlyIf);
    }

    public static CallFeatureGroup propertiesAgreeTrump(Call[] calls, PositionCallsFactory partnerBids, boolean agreeTrump) {
        return properties(calls, partnerBids, false, false, agreeTrump, null, null, null, null, null);
    }

    public static CallFeatureGroup properties(Call call, boolean forcing1Round, boolean agreeTrump, StaticConstraint onlyIf) {
        return properties(call, null, forcing1Round, false, agreeTrump, null, null, null, null, onlyIf);
    }

    public static CallFeatureGroup properties(Call call, boolean forcing1Round, String convention, StaticConstraint onlyIf) {
        return properties(call, null, forcing1Round, false, false, null, null, null, convention, onlyIf);
    }

    public static CallFeatureGroup properties(Call call, PositionCallsFactory partnerBids, boolean forcing1Round, String convention, StaticConstraint onlyIf) {
        return properties(call, partnerBids, forcing1Round, false, false, null, null, null, convention, onlyIf);
    }

    public static CallFeatureGroup properties(Call call, boolean forcing1Round) {
        return properties(call, null, forcing1Round, false, false, null, null, null, null, null);
    }

    public static CallFeatureGroup properties(Call call, boolean forcing1Round, String text, boolean isAnnounce) {
        return properties(call, null, forcing1Round, false, false, null, null, isAnnounce ? text : null, isAnnounce ? null : text, null);
    }

    public static CallFeatureGroup properties(Call[] calls, PositionCallsFactory partnerBids, boolean forcing1Round, boolean agreeTrump) {
        return properties(calls, partnerBids, forcing1Round, false, agreeTrump, null, null, null, null, null);
    }

    public static CallFeatureGroup properties(Call call, String alert) {
        return properties(call, null, false, false, false, null, alert, null, null, null);
    }

    public static CallFeatureGroup properties(Call call, String alert, StaticConstraint onlyIf) {
        return properties(call, null, false, false, false, null, alert, null, null, onlyIf);
    }

    public static StaticConstraint isSeat(int... seats) {
        return new SimpleStaticConstraint((call, ps) -> {
            for (int s : seats) if (ps.getSeat() == s) return true;
            return false;
        }, (call, ps) -> "seat " + Arrays.toString(seats));
    }

    public static StaticConstraint isLastBid(Call... calls) {
        return new SimpleStaticConstraint(
                (call, ps) -> {
                    Call last = ps.getBidHistory(0);

                    for (Call c : calls) {
                        if (java.util.Objects.equals(last, c)) {
                            return true;
                        }
                    }
                    return false;
                },
                (call, ps) -> {
                    if (calls.length == 1) {
                        return "last bid is " + calls[0];
                    }

                    return "last bid is one of " + Arrays.toString(calls);
                }
        );
    }

    public static StaticConstraint isLastBid(Call call) {
        return isLastBid(new Call[]{call});
    }

    public static StaticConstraint isLastBid(int level, Suit suit) {
        return new BidHistory(0, new Bid(level, suit));
    }

    public static StaticConstraint isLastBid(int level, Strain strain) {
        return new BidHistory(0, new Bid(level, strain));
    }

    /**
     * Sprawdza ile razy wcześniej gracz licytował dany kolor.
     *
     * @param count Liczba dotychczasowych licytacji koloru (0 = pierwszy raz, 1 = rebid, itd.)
     */
    public static StaticConstraint suitBidCount(int count) {
        return new SimpleStaticConstraint((call, ps) -> {
            if (!(call instanceof Bid)) return false;
            Suit s = ((Bid) call).getSuit();
            if (s == null) return false;
            int found = 0;
            for (int i = 0; i < ps.getCallCount(); i++) {
                Call c = ps.getCallDetails(i).getCall();
                if (c instanceof Bid && ((Bid) c).getSuit() == s) {
                    found++;
                }
            }
            return found == count;
        }, (call, ps) -> "suit already bid " + count + " times");
    }

    public static StaticConstraint partnerBidLevel(int min, int max) {
        return new SimpleStaticConstraint((call, ps) -> {
            Call last = ps.getPartner().getLastCall();
            if (last instanceof Bid) {
                Bid b = (Bid) last;
                int lv = b.getLevel();
                return lv >= min && lv <= max;
            } else {
                return false;
            }
        }, (call, ps) -> "level between " + min + " and " + max);
    }

    public static StaticConstraint partnerBidLevel(int lv) {
        return partnerBidLevel(lv, lv);
    }

    public static StaticConstraint isOpeningBid(Bid bid) {
        return new SimpleStaticConstraint((call, ps) -> java.util.Objects.equals(ps.getBiddingState().getOpeningBid(), bid));
    }

    public static StaticConstraint currentContract(Bid bid) {
        return new com.example.bridge.bidding.Constraints.CurrentContractIs(bid);
    }

    public static StaticConstraint currentContract(Suit... suits) {
        return new com.example.bridge.bidding.Constraints.CurrentContractSuit(suits);
    }

    public static StaticConstraint currentContractSuit(Suit... suits) {
        return new com.example.bridge.bidding.Constraints.CurrentContractSuit(suits);
    }

    public static final StaticConstraint OPPONENTS_HAVE_BID = new com.example.bridge.bidding.Constraints.OpponentsHaveBid();

    public static final StaticConstraint IS_CUE_BID = new IsCueBid(null);
    public static final StaticConstraint IS_NEW_SUIT = new NewSuit(null);
    public static final StaticConstraint IS_NOT_CUE_BID = not(IS_CUE_BID);
    public static final StaticConstraint IS_REVERSE_BID = new SimpleStaticConstraint((call, ps) -> ps.isReverse(call), "reverse");
    public static final StaticConstraint IS_NOT_REVERSE = not(IS_REVERSE_BID);
    public static final StaticConstraint IS_REBID = new BidHistory(0, null);
    public static final StaticConstraint IS_NOT_REBID = not(IS_REBID);
    public static final StaticConstraint IS_FORCED_TO_BID = new SimpleStaticConstraint((call, ps) -> ps.isForcedToBid(), "forced to bid");
    public static final StaticConstraint IS_FORCED_TO_GAME = new SimpleStaticConstraint((call, ps) -> ps.getPairState().isForcedToGame(), "forcing to game");
    public static final StaticConstraint IS_OPPS_CONTRACT = new SimpleStaticConstraint((call, ps) -> ps.isOpponentsContract(), "opps contract");
    public static final StaticConstraint IS_OUR_CONTRACT = new SimpleStaticConstraint((call, ps) -> ps.isOurContract(), "our contract");
    public static final StaticConstraint PASSED_HAND = new PassedHand(true);
    public static final StaticConstraint NOT_PASSED_HAND = new PassedHand(false);
    public static final StaticConstraint IS_OPENER = new SimpleStaticConstraint((call, ps) -> ps.getRole() == PositionRole.Opener, "is opener");
    public static final StaticConstraint IS_RESPONDER = new SimpleStaticConstraint((call, ps) -> ps.getRole() == PositionRole.Responder, "is responder");
    public static final StaticConstraint IS_OVERCALLER = new SimpleStaticConstraint((call, ps) -> ps.getRole() == PositionRole.Overcaller, "is overcaller");
    public static final StaticConstraint IS_ADVANCER = new SimpleStaticConstraint((call, ps) -> ps.getRole() == PositionRole.Advancer, "is advancer");

    public static StaticConstraint isRole(PositionRole role) {
        return new SimpleStaticConstraint((call, ps) -> ps.getRole() == role, "is " + role.name().toLowerCase());
    }
    public static final StaticConstraint CONTRACT_IS_AGREED_STRAIN = new SimpleStaticConstraint((call, ps) -> {
        Call contractBid = ps.getBiddingState().getContract().getBid();
        if (contractBid instanceof Bid) {
            Bid bid = (Bid) contractBid;
            // Zmiana: Teraz sprawdza jawnie uzgodniony trumpSuit w stanie pary, 
            // a nie tylko ostatnio pokazany kolor.
            Suit agreedTrump = ps.getPairState().getTrumpSuit();
            return ps.getBiddingState().getContract().isOurs(ps.getDirection()) && bid.getSuit() == agreedTrump && agreedTrump != null;
        }
        return false;
    }, "contract is agreed suit");

    public static HandConstraint setTrumpColor(Suit suit) {
        return new SetTrumpSuit(suit);
    }

    public static final StaticConstraint PARTNER_DID_NOT_SIGN_OFF = new SimpleStaticConstraint((call, ps) -> {
        return isPartnerDidNotSignOff(call, ps);
    }, "partner did not sign off");


    public static Boolean isPartnerDidNotSignOff(Call call, PositionState ps) {
        Call last = ps.getPartner().getLastCall();
        if (!(last instanceof Bid)) return true;
        Bid b = (Bid) last;
        // Za końcówkę (sign-off) uznajemy: 3NT, 4H, 4S oraz wszystkie odzywki na wysokości 5 lub wyżej
        boolean isGame = (b.getLevel() == 3 && b.getStrain() == Strain.NoTrump) ||
                (b.getLevel() == 4 && (b.getSuit() == Suit.Hearts || b.getSuit() == Suit.Spades)) ||
                (b.getLevel() >= 5);
        return !isGame;
    }

    public static StaticConstraint id(String id) {
        return new LogID(id);
    }

    public static StaticConstraint ruleDescription(String description) {
        return new com.example.bridge.bidding.Constraints.RuleDescription(description);
    }

    public static StaticConstraint ruleShow(int flag) {
        return new com.example.bridge.bidding.Constraints.RuleShow(flag);
    }

    public static Constraint note(String text) {
        return new Note(text);
    }

    public static Constraint and(Constraint... constraints) {
        return new ConstraintGroup(constraints);
    }

    public static StaticConstraint staticAnd(StaticConstraint... constraints) {
        return new ConstraintGroup(constraints);
    }

    public static StaticConstraint not(StaticConstraint c) {
        return new SimpleStaticConstraint((call, ps) -> !c.conforms(call, ps), (call, ps) -> {
            if (c instanceof IDescribeConstraint) {
                String desc = ((IDescribeConstraint) c).describe(call, ps);
                return (desc == null || desc.isEmpty()) ? null : "not " + desc;
            }
            return null;
        });
    }

    public static HandConstraint not(HandConstraint c) {
        return new HandConstraint() {
            @Override
            public boolean conforms(Call call, PositionState ps, HandSummary hs) {
                if (!ps.hasHand() || hs != ps.getPrivateHandSummary()) {
                    return true;
                }
                return !c.conforms(call, ps, hs);
            }
        };
    }

    public static StaticConstraint isJump(int... jumpLevels) {
        return new JumpBid(jumpLevels);
    }

    public static final StaticConstraint IS_NON_JUMP = isJump(0);
    public static final StaticConstraint IS_SINGLE_JUMP = isJump(1);
    public static final StaticConstraint IS_DOUBLE_JUMP = isJump(2);
    public static final StaticConstraint IS_ANY_JUMP = isJump(1, 2);
    public static final StaticConstraint IS_JUMP_SHIFT = staticAnd(IS_SINGLE_JUMP, new NewSuit(null));
    public static final StaticConstraint LAST_BID_WAS_JUMP = new com.example.bridge.bidding.Constraints.LastBidWasJump(1);

    public static final StaticConstraint IS_VUL = new SimpleStaticConstraint((call, ps) -> ps.isVulnerable(), "vul");
    public static final StaticConstraint IS_NOT_VUL = not(IS_VUL);
    public static final StaticConstraint IS_FAV_VUL = new SimpleStaticConstraint((call, ps) -> !ps.isVulnerable() && ps.getRHO().isVulnerable(), "favorable vul");
    public static final StaticConstraint IS_UNFAV_VUL = new SimpleStaticConstraint((call, ps) -> ps.isVulnerable() && !ps.getRHO().isVulnerable(), "unfavorable vul");
    public static final StaticConstraint BOTH_VUL = new SimpleStaticConstraint((call, ps) -> ps.isVulnerable() && ps.getRHO().isVulnerable(), "all vul");
    public static final StaticConstraint BOTH_NOT_VUL = new SimpleStaticConstraint((call, ps) -> !ps.isVulnerable() && !ps.getRHO().isVulnerable(), "none vul");
    public static final StaticConstraint IS_FINAL_CALL = new SimpleStaticConstraint((call, ps) -> ps.getBiddingState().getContract().isPassEndsAuction(), "pass ends auction");
    public static final StaticConstraint IS_NOT_FINAL_CALL = not(IS_FINAL_CALL);

    public static StaticConstraint partner(Constraint constraint) {
        return new PositionProxy(PositionProxy.RelativePosition.Partner, constraint);
    }

    public static StaticConstraint partner(HandConstraint constraint) {
        return new PositionProxy(PositionProxy.RelativePosition.Partner, constraint);
    }

    public static StaticConstraint rho(Constraint constraint) {
        return new PositionProxy(PositionProxy.RelativePosition.RHO, constraint);
    }

    public static StaticConstraint rho(HandConstraint constraint) {
        return new PositionProxy(PositionProxy.RelativePosition.RHO, constraint);
    }

    public static StaticConstraint lho(Constraint constraint) {
        return new PositionProxy(PositionProxy.RelativePosition.LHO, constraint);
    }

    public static StaticConstraint lho(HandConstraint constraint) {
        return new PositionProxy(PositionProxy.RelativePosition.LHO, constraint);
    }

    public static StaticConstraint hasShownSuit(Suit suit, boolean eitherPartner) {
        return new HasShownSuit(suit, eitherPartner);
    }

    public static final StaticConstraint IS_PARTNERS_SUIT = partner(hasShownSuit(null, false));

    public static HandConstraint partnerLastSuitShape(int min, int max) {
        return new HandConstraint() {
            @Override
            public boolean conforms(Call call, PositionState ps, HandSummary hs) {
                Suit lastSuit = ps.getPairState().getLastShownSuit();
                if (lastSuit == null) return false;
                Range shape = hs.getSuits().get(lastSuit).getShape();
                return shape.getMax() >= min && shape.getMin() <= max;
            }
        };
    }

    public static HandConstraint partnerLastSuitShape(Range range) {
        return partnerLastSuitShape(range.getMin(), range.getMax());
    }

    public static HandConstraint othersAtLeast(int min) {
        return new Shape.ShowsOthersShape(null, min);
    }

    public static HandConstraint shapeOthers(Suit skipSuit, int min) {
        return new Shape.ShowsOthersShape(skipSuit, min);
    }

    public static StaticConstraint partnerLastBidLevel(int... levels) {
        return new SimpleStaticConstraint((call, ps) -> {
            Call last = ps.getPartner().getLastCall();
            if (!(last instanceof Bid)) {
                return false;
            }
            int lastLevel = ((Bid) last).getLevel();
            for (int level : levels) {
                if (lastLevel == level) {
                    return true;
                }
            }
            return false;
        }, (call, ps) -> "partner's last bid at level " + Arrays.toString(levels));
    }

    public static HandConstraint noFit(int minToFit) {
        return new PairMaxShape.PairShowsMaxShape(minToFit - 1);
    }

    public static HandConstraint noFit(int minToFit, boolean majorOnly, boolean minorOnly) {
        return new PairMaxShape.PairShowsMaxShape(minToFit - 1, majorOnly, minorOnly);
    }

    public static HandConstraint noFit() {
        return noFit(8);
    }

    public static HandConstraint noFitMajor() {
        return noFit(8, true, false);
    }

    public static HandConstraint noFitMinor() {
        return noFit(8, false, true);
    }

    public static StaticConstraint isPartnersSuit() {
        return IS_PARTNERS_SUIT;
    }

    public static StaticConstraint isPassedHand() {
        return PASSED_HAND;
    }

    public static HandConstraint dummyPoints(int min, int max) {
        return new Points.ShowsPoints(null, min, max, Points.PointType.Dummy);
    }

    public static HandConstraint dummyPoints(Suit suit, Range range) {
        return new Points.ShowsPoints(suit, range.getMin(), range.getMax(), Points.PointType.Dummy);
    }

    public static HandConstraint dummyPoints(Suit suit, int min, int max) {
        return new Points.ShowsPoints(suit, min, max, Points.PointType.Dummy);
    }

    public static HandConstraint dummyPoints(Range range) {
        return dummyPoints(range.getMin(), range.getMax());
    }

    public static HandConstraint shape(Suit suit, int count) {
        return new Shape.ShowsShape(suit, count, count);
    }

    public static HandConstraint shape(int count) {
        return new Shape.ShowsShape(null, count, count);
    }

    public static HandConstraint shape(Suit skipSuit, int min, boolean others) {
        if (others) return new Shape.ShowsOthersShape(skipSuit, min);
        return new Shape.ShowsShape(skipSuit, min, min);
    }

    public static HandConstraint fit(int count, Suit suit, boolean desiredValue) {
        return new PairMinShape.PairShowsMinShape(suit, count, desiredValue);
    }

    public static HandConstraint fit(int count, Suit suit) {
        return fit(count, suit, true);
    }

    public static HandConstraint fit(Suit suit, boolean desiredValue) {
        return fit(8, suit, desiredValue);
    }

    public static final HandConstraint FIT_8_PLUS = fit(8);

    public static final HandConstraint BALANCED = new Balanced.ShowsBalanced(true, false, false, false);
    public static final HandConstraint NOT_PAIR_BALANCED = new Balanced.ShowsBalanced(false, false, false, true);
    public static final HandConstraint PAIR_BALANCED = new Balanced.ShowsBalanced(false, true, false, false);
    public static final HandConstraint NOT_BALANCED = new Balanced.ShowsBalanced(false, false, true, false);
    public static final HandConstraint FLAT = new Flat.ShowsFlat(true);
    public static final HandConstraint NOT_FLAT = new Flat.ShowsFlat(false);
    public static final HandConstraint LONGEST_SUIT = new LongestSuit.ShowsLongestSuit(null);
    public static final HandConstraint SHAPE_4441 = new Shape4441.Shows4441();
    public static final HandConstraint SHAPE_5332 = new com.example.bridge.bidding.Constraints.Shape5332.Shows5332();

    public static HandConstraint shape4441() {
        return SHAPE_4441;
    }

    public static HandConstraint shape4441(Suit singletonSuit) {
        return new Shape4441.Shows4441(singletonSuit);
    }

    public static HandConstraint shape5332() {
        return SHAPE_5332;
    }

    public static HandConstraint shape5332(Suit fiveCardSuit) {
        return new com.example.bridge.bidding.Constraints.Shape5332.Shows5332(fiveCardSuit);
    }

    public static final HandConstraint SHAPE_5422 = new Shape5422.Shows5422();

    public static HandConstraint shape5422() {
        return SHAPE_5422;
    }

    public static HandConstraint shape5422(Suit suit5) {
        return new Shape5422.Shows5422(suit5);
    }

    public static HandConstraint shape5422(Suit suit5, Suit suit4) {
        return new Shape5422.Shows5422(suit5, suit4);
    }

    public static final HandConstraint SHAPE_6511 = new Shape6511.Shows6511();

    public static HandConstraint shape6511() {
        return SHAPE_6511;
    }

    public static HandConstraint shape6511(Suit suit6) {
        return new Shape6511.Shows6511(suit6);
    }

    public static HandConstraint shape6511(Suit suit6, Suit suit5) {
        return new Shape6511.Shows6511(suit6, suit5);
    }

    public static final HandConstraint SHAPE_5431 = new com.example.bridge.bidding.Constraints.Shape5431.Shows5431();

    public static HandConstraint shape5431() {
        return SHAPE_5431;
    }

    public static HandConstraint shape5431(Suit suit5) {
        return new com.example.bridge.bidding.Constraints.Shape5431.Shows5431(suit5);
    }

    public static HandConstraint shape5431(Suit suit5, Suit suit4) {
        return new com.example.bridge.bidding.Constraints.Shape5431.Shows5431(suit5, suit4);
    }

    public static final HandConstraint SHAPE_4333 = new Shape4333.Shows4333();

    public static HandConstraint shape4333() {
        return SHAPE_4333;
    }

    public static HandConstraint shape4333(Suit fourCardSuit) {
        return new Shape4333.Shows4333(fourCardSuit);
    }

    public static HandConstraint longerThan(Suit worse) {
        return new BetterSuit.ShowsBetterSuit(null, worse, worse, true);
    }

    public static HandConstraint longerOrEqualTo(Suit worse) {
        return new BetterSuit.ShowsBetterSuit(null, worse, null, true);
    }

    public static HandConstraint longer(Suit better, Suit worse) {
        return new BetterSuit.ShowsBetterSuit(better, worse, worse, true);
    }

    public static HandConstraint longerOrEqual(Suit better, Suit worse) {
        return new BetterSuit.ShowsBetterSuit(better, worse, better, true);
    }

    public static HandConstraint betterThan(Suit worse) {
        return new BetterSuit.ShowsBetterSuit(null, worse, worse, false);
    }

    public static HandConstraint betterThan(Suit better, Suit worse) {
        return new BetterSuit.ShowsBetterSuit(better, worse, worse, false);
    }

    public static HandConstraint betterOrEqualTo(Suit worse) {
        return new BetterSuit.ShowsBetterSuit(null, worse, null, false);
    }

    public static HandConstraint betterOrEqualTo(Suit better, Suit worse) {
        return new BetterSuit.ShowsBetterSuit(better, worse, better, false);
    }

    public static Constraint longestMajor(int max) {
        return and(shape(Suit.Hearts, 0, max), shape(Suit.Spades, 0, max));
    }

    public static Constraint kings(int... count) {
        return new Kings(count);
    }

    public static Constraint kings(Suit excludeSuit, int... count) {
        return new Kings(excludeSuit, count);
    }

    public static Constraint pairKings(int... count) {
        return new PairKings(count);
    }

    public static Constraint pairKings(int min, int max) {
        return new PairKings(min, max);
    }

    public static Constraint maxPairKings(int max) {
        return new PairKings(0, max);
    }

    public static Constraint sumPairAcesAndKings(int... count) {
        return new SumPairAcesAndKings(count);
    }

    public static Constraint sumPairAcesAndKings(int min, int max) {
        return new SumPairAcesAndKings(new Range(min, max));
    }

    public static Constraint sumPairAcesAndKings(String description, int... count) {
        return new SumPairAcesAndKings(description, count);
    }

    public static Constraint sumPairAcesAndKings(String description, int min, int max) {
        return new SumPairAcesAndKings(description, new Range(min, max));
    }

    public static HandConstraint pairHighCardPoints(int min, int max) {
        return new PairPoints.PairShowsPoints(min, max, true);
    }

    public static HandConstraint pairHighCardPoints(Range range) {
        return new PairPoints.PairShowsPoints(range.getMin(), range.getMax(), true);
    }

    public static HandConstraint keyCards(Suit suit, int... count) {
        return new KeyCards(suit, null, count);
    }

    public static HandConstraint keyCards(Suit suit, Boolean hasQueen, int... count) {
        return new KeyCards(suit, hasQueen, count);
    }

    public static HandConstraint pairKeyCards(Suit suit, Boolean hasQueen, int... count) {
        return new PairKeyCards(suit, hasQueen, count);
    }

    public static HandConstraint hasQueen(Suit suit) {
        return new HasQueen(suit, true);
    }

    public static HandConstraint hasQueen(Suit suit, boolean desiredValue) {
        return new HasQueen(suit, desiredValue);
    }

    public static HandConstraint hasTrumpQueen() {
        return new HasQueen(null, true);
    }

    public static HandConstraint hasTrumpQueen(boolean desiredValue) {
        return new HasQueen(null, desiredValue);
    }

    public static HandConstraint quality(SuitQuality min, SuitQuality max) {
        return new HasQuality.ShowsQuality(null, min, max);
    }

    public static HandConstraint quality(Suit suit, SuitQuality min, SuitQuality max) {
        return new HasQuality.ShowsQuality(suit, min, max);
    }

    public static final HandConstraint DECENT_PLUS_SUIT = quality(SuitQuality.Decent, SuitQuality.Solid);
    public static final HandConstraint GOOD_PLUS_SUIT = quality(SuitQuality.Good, SuitQuality.Solid);
    public static final HandConstraint EXCELLENT_PLUS_SUIT = quality(SuitQuality.Excellent, SuitQuality.Solid);
    public static final HandConstraint BAD_SUIT = quality(SuitQuality.Poor, SuitQuality.Poor);

    public static HandConstraint decentPlusSuit(Suit suit) {
        return quality(suit, SuitQuality.Decent, SuitQuality.Solid);
    }

    public static HandConstraint goodPlusSuit(Suit suit) {
        return quality(suit, SuitQuality.Good, SuitQuality.Solid);
    }

    public static HandConstraint excellentPlusSuit(Suit suit) {
        return quality(suit, SuitQuality.Excellent, SuitQuality.Solid);
    }

    public static HandConstraint showsBadSuit(Suit suit) {
        return quality(suit, SuitQuality.Poor, SuitQuality.Poor);
    }

    public static HandConstraint suitLosers(int min, int max, Suit suit) {
        return new Losers.ShowsLosers(false, suit, min, max);
    }

    public static HandConstraint suitLosers(int min, int max) {
        return suitLosers(min, max, null);
    }

    public static Constraint takeoutSuit(Suit suit) {
        return and(new TakeoutSuit(suit), IS_NOT_CUE_BID);
    }

    public static Constraint takeoutSuit() {
        return takeoutSuit(null);
    }

    public static Constraint ruleOf17(Suit suit) {
        return new RuleOf17(suit);
    }

    public static Constraint ruleOf17() {
        return ruleOf17(null);
    }

    public static HandConstraint betterMinor(Suit suit) {
        return new BetterMinor(suit);
    }

    public static HandConstraint betterMinor() {
        return betterMinor(null);
    }

    public static HandConstraint ruleOf9() {
        return new RuleOf9();
    }

    public static HandConstraint secondSuit(Suit exclude, int min) {
        return new TwoSuiter(exclude, min);
    }

    public static HandConstraint twoSuiter(int min) {
        return new TwoSuiter(null, min);
    }

    public static HandConstraint hasShortness(int min, int max) {
        return new HasShortness(min, max);
    }

    public static HandConstraint hasMultipleShortness(int count, int min, int max) {
        class MultipleShortness extends HandConstraint implements IDescribeConstraint {
            @Override
            public boolean conforms(Call call, PositionState ps, HandSummary hs) {
                int found = 0;
                for (Suit s : Suit.values()) {
                    Range shape = hs.getSuits().get(s).getShape();
                    if (shape.getMin() <= max && shape.getMax() >= min) {
                        found++;
                    }
                }
                return found >= count;
            }

            @Override
            public String describe(Call call, PositionState ps) {
                return count + " shortnesses (" + min + "-" + max + ")";
            }
        }
        return new MultipleShortness();
    }

    public static final HandConstraint OPPS_STOPPED = new OppsStopped.ShowsOppsStopped(true);
    public static final HandConstraint OPPS_NOT_STOPPED = new OppsStopped.ShowsOppsStopped(false);

    public static HandConstraint stopped(Suit suit) {
        return new OppsStopped.ShowsSuitStopped(suit, true);
    }

    public static HandConstraint stopped() {
        return stopped(null);
    }

    public static HandConstraint notStopped(Suit suit) {
        return new OppsStopped.ShowsSuitStopped(suit, false);
    }

    public static HandConstraint notStopped() {
        return notStopped(null);
    }

    public static final HandConstraint REVERSE_SHAPE = new ReverseShape.ShowsReverseShape();

    public static Constraint breakConstraint(boolean isStatic, String name) {
        if (isStatic) return new Break.StaticBreak(name);
        return new Break.HandBreak(name);
    }

    public static Constraint agreedStrain(Strain... strains) {
        return new AgreedStrain(strains);
    }

    public static StaticConstraint isBidAvailable(int level, Suit suit) {
        return new SimpleStaticConstraint((call, ps) -> ps.isValidNextCall(new Bid(level, suit)),
                (call, ps) -> "bid " + level + suit.toSymbol() + " available");
    }

    public static Constraint raisePartner(Suit suit, int jump, int fit) {
        return and(partner(hasShownSuit(suit, false)), fit(fit, suit), isJump(jump));
    }

    public static Constraint raisePartner() {
        return raisePartner(null, 0, 8);
    }

    public static HandConstraint passIn4thSeat() {
        return new PassIn4thSeat();
    }

    public static class Note extends StaticConstraint implements IDescribeConstraint {
        private final String text;

        public Note(String text) {
            this.text = text;
            this.includeInDescription = true;
        }

        @Override
        public boolean conforms(Call call, PositionState ps) {
            return true;
        }

        @Override
        public String describe(Call call, PositionState ps) {
            return text;
        }
    }
}