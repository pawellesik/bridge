package com.example.bridge.bidding.Conventions;

import com.example.bridge.bidding.Constraints.Shape;
import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Bidder;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.CallFeature;
import com.example.bridge.bidding.Tools.HandSummary;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Range;
import com.example.bridge.bidding.Tools.Suit;

import java.util.ArrayList;
import java.util.List;

public class BlackwoodWJ2025 extends Bidder {
    private static final Range PAIR_32_40 = new Range(32, 100);
    private static final Range PAIR_36_40 = new Range(36, 100);
    public static final Range OPEN_15_17 = new Range(15, 17);

    public static Iterable<CallFeature> initiateConvention(PositionState ps) {
        List<CallFeature> bids = new ArrayList<>();
        Suit suit = getAgreedSuit(ps);
        boolean hasRealFit = hasRealAgreedFit(ps, suit);

        if (suit != null) {
            if (hasRealFit) {
                bids.add(shows(Bid._4NT, setTrumpColor(suit), pairPoints(suit, PAIR_32_40.getMin(), PAIR_32_40.getMax()), ruleShow(1), ruleDescription("Blackwood"), id("BlackwoodWJ2025.initiateConvention _4NT 1")));
            } else {
                // Gdy NIE Mamy fitu: sprawdzamy czyste punkty honorowe HCP (32+ HCP) bez doliczania krótkości, nie ustawiamy atutu
                bids.add(shows(Bid._4NT, pairHighCardPoints(PAIR_32_40.getMin(), PAIR_32_40.getMax()), ruleShow(1), ruleDescription("Blackwood"), id("BlackwoodWJ2025.initiateConvention _4NT 3")));
            }

            bids.add(shows(Bid._4NT, highCardPoints(OPEN_15_17), fit(2, Suit.Hearts, false), partner(new Shape.HasMinShape(Suit.Hearts, 6)), ruleShow(1), ruleDescription("Blackwood"), id("BlackwoodWJ2025.initiateConvention _4NT 4")));
            bids.add(shows(Bid._4NT, highCardPoints(OPEN_15_17), fit(2, Suit.Spades, false), partner(new Shape.HasMinShape(Suit.Spades, 6)), ruleShow(1), ruleDescription("Blackwood"), id("BlackwoodWJ2025.initiateConvention _4NT 5")));
            bids.add(shows(Bid._4NT, highCardPoints(OPEN_15_17), fit(2, Suit.Clubs, false), partner(new Shape.HasMinShape(Suit.Clubs, 6)), ruleShow(1), ruleDescription("Blackwood"), id("BlackwoodWJ2025.initiateConvention _4NT 6")));

            bids.add(properties(Bid._4NT, BlackwoodWJ2025::respondKeyCards, true, "Blackwood"));
        }
        return bids;
    }

    private static boolean hasRealAgreedFit(PositionState ps, Suit suit) {
        if (ps == null || suit == null) return false;
        if (ps.getPairState().getTrumpSuit() != null) return true;

        HandSummary hs2 = ps.getPartner() != null ? ps.getPartner().getPublicHandSummary() : null;
        if (hs2 != null) {
            int suitsWithMin5 = 0;
            for (Suit s : Suit.values()) {
                HandSummary.SuitSummary ss = hs2.getSuits().get(s);
                if (ss != null && ss.getShape() != null && ss.getShape().getMin() >= 5) {
                    suitsWithMin5++;
                }
            }
            if (suitsWithMin5 > 1) {
                return false;
            }
        }

        HandSummary hs1 = ps.getPrivateHandSummary() != null ? ps.getPrivateHandSummary() : ps.getPublicHandSummary();

        if (hs1 != null && hs2 != null) {
            HandSummary.SuitSummary ss1 = hs1.getSuits().get(suit);
            HandSummary.SuitSummary ss2 = hs2.getSuits().get(suit);
            if (ss1 != null && ss2 != null) {
                Range shape1 = ss1.getShape();
                Range shape2 = ss2.getShape();
                if (shape1 != null && shape2 != null) {
                    return (shape1.getMin() + shape2.getMin() >= 8);
                }
            }
        }

        return false;
    }

    private static Suit getAgreedSuit(PositionState ps) {
        if (ps == null) return null;

        Suit trump = ps.getPairState().getTrumpSuit();
        if (trump != null) return trump;

        if (ps.getPartner() != null) {
            com.example.bridge.bidding.Tools.CallDetails partnerCallDetails = ps.getPartner().getLastCallDetails();
            if (partnerCallDetails != null) {
                // A) Sprawdzamy, czy w regułach odzywki partnera występuje TransferSuit
                for (com.example.bridge.bidding.Tools.BidRule rule : partnerCallDetails.getRules()) {
                    for (com.example.bridge.bidding.Tools.Constraint c : rule.getConstraints()) {
                        if (c instanceof com.example.bridge.bidding.Constraints.TransferSuit) {
                            return ((com.example.bridge.bidding.Constraints.TransferSuit) c).getTargetSuit();
                        }
                    }
                }

                // B) Sprawdzamy jawne TransferSuit w CallProperties
                if (partnerCallDetails.getProperties() != null && partnerCallDetails.getProperties().getTransferSuit() != null) {
                    return partnerCallDetails.getProperties().getTransferSuit();
                }

                String desc = partnerCallDetails.getMatchedDescription(ps.getPartner());
                if (desc != null) {
                    String lower = desc.toLowerCase();
                    if (lower.contains("transfer")) {
                        if (lower.contains("heart") || lower.contains("kier")) return Suit.Hearts;
                        if (lower.contains("spade") || lower.contains("pik")) return Suit.Spades;
                        if (lower.contains("club") || lower.contains("tref")) return Suit.Clubs;
                        if (lower.contains("diamond") || lower.contains("kar")) return Suit.Diamonds;

                        Call partnerCall = partnerCallDetails.getCall();
                        if (partnerCall instanceof Bid) {
                            Suit bSuit = ((Bid) partnerCall).getSuit();
                            if (bSuit == Suit.Diamonds) return Suit.Hearts;
                            if (bSuit == Suit.Hearts) return Suit.Spades;
                            if (bSuit == Suit.Spades) return Suit.Clubs;
                            if (bSuit == Suit.Clubs) return Suit.Diamonds;
                        }
                    }
                }
            }
        }

        return ps.getPairState().getLastShownSuit();
    }

    public static PositionCalls respondKeyCards(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        Suit suit = getAgreedSuit(ps);
        if (suit != null) {
            choices.addRules(
                    properties(new Call[]{Bid._5C, Bid._5D, Bid._5H, Bid._5S}, BlackwoodWJ2025::placeContract, true),
                    shows(Bid._5C, keyCards(suit, 1, 4), ruleShow(1), ruleDescription("Blackwood: 1 or 4 Key Cards")),
                    shows(Bid._5D, keyCards(suit, 0, 3), ruleShow(1), ruleDescription("Blackwood: 0 or 3 Key Cards")),
                    shows(Bid._5H, keyCards(suit, false, 2, 5), ruleShow(1), ruleDescription("Blackwood: 2 or 5 Key Cards (without Queen)")),
                    shows(Bid._5S, keyCards(suit, true, 2, 5), ruleShow(1), ruleDescription("Blackwood: 2 or 5 Key Cards with Queen"))
            );
            return choices;
        }
        throw new RuntimeException("This should never happen. No agreed suit.");
    }

    public static PositionCalls placeContract(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        Suit suit = getAgreedSuit(ps);
        if (suit != null) {
            Suit fitSuit = findAnyFitSuit(ps);

            choices.addRules(
                    properties(Bid._5NT, BlackwoodWJ2025::respondKings, true),

                    shows(Bid._5NT, pairKeyCards(suit, true, 5), pairPoints(PAIR_36_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings")),
                    shows(Bid._5NT, pairKeyCards(suit, true, 5), pairPoints(PAIR_32_40), fit(9, suit), ruleShow(1), ruleDescription("Blackwood: Ask for Kings"))
            );

            if (fitSuit != null) {
                choices.addRules(
                        shows(new Bid(6, fitSuit), setTrumpColor(fitSuit), pairPoints(PAIR_32_40), pairKeyCards(suit, null, 4, 5, 6)),
                        shows(new Bid(5, fitSuit), setTrumpColor(fitSuit), pairKeyCards(suit, null, 0, 1, 2, 3)),
                        shows(new Bid(6, fitSuit), setTrumpColor(fitSuit), IS_NON_JUMP, pairKeyCards(suit, null, 0, 1, 2, 3)),
                        shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN, pairKeyCards(suit, null, 0, 1, 2, 3))
                );
            } else {
                choices.addRules(
                        shows(Bid._6NT, pairPoints(PAIR_32_40), pairKeyCards(suit, null, 4, 5, 6)),
                        shows(Bid._5NT, pairKeyCards(suit, null, 0, 1, 2, 3)),
                        shows(Bid._6NT, IS_NON_JUMP, pairKeyCards(suit, null, 0, 1, 2, 3)),
                        shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN, pairKeyCards(suit, null, 0, 1, 2, 3))
                );
            }

            return choices;
        }
        throw new RuntimeException("This should not happen");
    }

    public static PositionCalls respondKings(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                properties(new Call[]{Bid._6C, Bid._6D, Bid._6H, Bid._6S}, BlackwoodWJ2025::tryGrandSlam, true),
                shows(Bid._6C, kings(0, 4), ruleShow(1), ruleDescription("Blackwood: 0 or 4 Kings")),
                shows(Bid._6D, kings(1), ruleShow(1), ruleDescription("Blackwood: 1 King")),
                shows(Bid._6H, kings(2), ruleShow(1), ruleDescription("Blackwood: 2 Kings")),
                shows(Bid._6S, kings(3), ruleShow(1), ruleDescription("Blackwood: 3 Kings"))
        );
        return choices;
    }

    public static PositionCalls tryGrandSlam(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        Suit suit = getAgreedSuit(ps);
        if (suit != null) {
            Suit fitSuit = findAnyFitSuit(ps);

            if (fitSuit != null) {
                choices.addRules(
                        shows(new Bid(7, fitSuit), setTrumpColor(fitSuit), pairKeyCards(suit, true, 5), pairKings(4)),
                        shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN),
                        shows(new Bid(6, fitSuit), setTrumpColor(fitSuit)),
                        shows(new Bid(7, fitSuit), setTrumpColor(fitSuit))
                );
            } else {
                choices.addRules(
                        shows(Bid._7NT, pairKeyCards(suit, true, 5), pairKings(4)),
                        shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN),
                        shows(Bid._6NT),
                        shows(Bid._7NT)
                );
            }
            return choices;
        }
        throw new RuntimeException("This should not happen");
    }

    private static Suit findAnyFitSuit(PositionState ps) {
        if (ps == null) return null;

        Suit trump = ps.getPairState().getTrumpSuit();
        if (trump != null) return trump;

        HandSummary hs1 = ps.getPrivateHandSummary() != null ? ps.getPrivateHandSummary() : ps.getPublicHandSummary();
        HandSummary hs2 = ps.getPartner() != null ? ps.getPartner().getPublicHandSummary() : null;

        if (hs1 == null || hs2 == null) return null;

        Suit bestSuit = null;
        int maxFit = 7; // Szukamy fitu 8+ kart

        Suit[] preferredOrder = new Suit[]{Suit.Spades, Suit.Hearts, Suit.Clubs, Suit.Diamonds};

        for (Suit s : preferredOrder) {
            HandSummary.SuitSummary ss1 = hs1.getSuits().get(s);
            HandSummary.SuitSummary ss2 = hs2.getSuits().get(s);
            if (ss1 != null && ss2 != null) {
                Range shape1 = ss1.getShape();
                Range shape2 = ss2.getShape();
                if (shape1 != null && shape2 != null) {
                    int total = shape1.getMin() + shape2.getMin();
                    if (total > maxFit) {
                        maxFit = total;
                        bestSuit = s;
                    }
                }
            }
        }
        return bestSuit;
    }
}
