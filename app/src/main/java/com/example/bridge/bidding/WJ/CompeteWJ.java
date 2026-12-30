package com.example.bridge.bidding.WJ;

import static com.example.bridge.bidding.Tools.Strain.Hearts;
import static com.example.bridge.bidding.Tools.Strain.Spades;

import com.example.bridge.bidding.Constraints.Shape;
import com.example.bridge.bidding.Conventions.Blackwood102;
import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.CallFeature;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Range;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.WJ2025;

import java.util.ArrayList;
import java.util.List;

public class CompeteWJ extends WJ2025 {

    public static final HandConstraint BID_18_40 = highCardPoints(18, 40);
    public static final Range PAIR_GAME_INVITE = new Range(23, 24);

    public static final Range PAIR_GAME = new Range(25, 31);
    public static final Range PAIR_MINOR_GAME = new Range(27, 31);
    public static final Range PAIR_LOW_GAME = new Range(16, 24);
    public static final HandConstraint BID_7_49 = highCardPoints(7, 40);

    public static Iterable<CallFeature> bids(PositionState ps) {
        List<CallFeature> bids = new ArrayList<>();

        bids.add(shows(Bid._4H, pairHighCardPoints(PAIR_GAME), FIT_8_PLUS, setTrumpColor(Suit.Hearts), id("CompeteWJ2025.compBids FIT_8_PLUS pairHighCardPoints PAIR_GAME _4H")));
        bids.add(shows(Bid._4S, pairHighCardPoints(PAIR_GAME), FIT_8_PLUS, setTrumpColor(Suit.Spades), id("CompeteWJ2025.compBids FIT_8_PLUS pairHighCardPoints PAIR_GAME _4S")));

        bids.add(shows(Bid._4H, pairPoints(PAIR_GAME), FIT_8_PLUS, setTrumpColor(Suit.Hearts), id("CompeteWJ2025.compBids FIT_8_PLUS pairPoints PAIR_GAME _4H")));
        bids.add(shows(Bid._4S, pairPoints(PAIR_GAME), FIT_8_PLUS, setTrumpColor(Suit.Spades), id("CompeteWJ2025.compBids FIT_8_PLUS pairPoints PAIR_GAME _4S")));

        bids.add(shows(Bid._4S, pairPoints(PAIR_GAME), agreedStrain(Spades), setTrumpColor(Suit.Spades), id("CompeteWJ2025.compBids agreedStrain(Spades) PAIR_GAME _4S")));
        bids.add(shows(Bid._4H, pairPoints(PAIR_GAME), agreedStrain(Hearts), setTrumpColor(Suit.Hearts), id("CompeteWJ2025.compBids agreedStrain(Spades) PAIR_GAME _4H")));

        bids.add(shows(Bid._4H, pairHighCardPoints(PAIR_GAME_INVITE), FIT_8_PLUS, IS_FORCED_TO_GAME, setTrumpColor(Suit.Hearts), id("CompeteWJ2025.compBids PAIR_GAME_INVITE _4H")));
        bids.add(shows(Bid._4S, pairHighCardPoints(PAIR_GAME_INVITE), FIT_8_PLUS, IS_FORCED_TO_GAME, setTrumpColor(Suit.Spades), id("CompeteWJ2025.compBids PAIR_GAME_INVITE _4S")));

        bids.add(shows(Bid._2C, pairHighCardPoints(PAIR_LOW_GAME), FIT_8_PLUS, setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids _2C")));
        bids.add(shows(Bid._2D, pairHighCardPoints(PAIR_LOW_GAME), FIT_8_PLUS, setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids _2D")));
        bids.add(shows(Bid._2H, pairHighCardPoints(PAIR_LOW_GAME), FIT_8_PLUS, setTrumpColor(Suit.Hearts), id("CompeteWJ2025.compBids _2H")));
        bids.add(shows(Bid._2S, pairHighCardPoints(PAIR_LOW_GAME), FIT_8_PLUS, setTrumpColor(Suit.Spades), id("CompeteWJ2025.compBids _2S")));

        bids.add(shows(Bid._3C, pairHighCardPoints(PAIR_LOW_GAME), FIT_8_PLUS, noFit(), not(currentContract(Bid._2C)), setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids FIT_8_PLUS _3C")));
        bids.add(shows(Bid._3D, pairHighCardPoints(PAIR_LOW_GAME), FIT_8_PLUS, noFit(), not(currentContract(Bid._2D)), setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids FIT_8_PLUS _3D")));

        bids.add(shows(Bid._5C, pairHighCardPoints(PAIR_MINOR_GAME), fit(9), PARTNER_DID_NOT_SIGN_OFF, setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids fit(9), _5C")));
        bids.add(shows(Bid._5D, pairHighCardPoints(PAIR_MINOR_GAME), fit(9), PARTNER_DID_NOT_SIGN_OFF, setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids fit(9) _5D")));
        bids.add(shows(Bid._5C, pairPoints(PAIR_GAME), fit(9), PARTNER_DID_NOT_SIGN_OFF, setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids pairPoints, _5C")));
        bids.add(shows(Bid._5D, pairPoints(PAIR_GAME), fit(9), PARTNER_DID_NOT_SIGN_OFF, setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids 1 pairPoints _5D")));

        bids.add(shows(Bid._3NT, pairHighCardPoints(PAIR_GAME), PAIR_BALANCED, id("CompeteWJ2025.compBids PAIR_BALANCED PAIR_GAME _3NT")));

        bids.add(shows(Bid._5C, pairHighCardPoints(PAIR_MINOR_GAME), FIT_8_PLUS, PARTNER_DID_NOT_SIGN_OFF, setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids PAIR_MINOR_GAME, _5C")));
        bids.add(shows(Bid._5D, pairHighCardPoints(PAIR_MINOR_GAME), FIT_8_PLUS, PARTNER_DID_NOT_SIGN_OFF, setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids PAIR_MINOR_GAME _5D")));

        bids.add(shows(Bid._5C, pairHighCardPoints(PAIR_GAME), FIT_8_PLUS, PARTNER_DID_NOT_SIGN_OFF, IS_FORCED_TO_GAME, setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids IS_FORCED_TO_GAME _5C")));
        bids.add(shows(Bid._5D, pairHighCardPoints(PAIR_GAME), FIT_8_PLUS, PARTNER_DID_NOT_SIGN_OFF, IS_FORCED_TO_GAME, setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids IS_FORCED_TO_GAME _5D")));
        bids.add(shows(Bid._5C, pairPoints(PAIR_MINOR_GAME), FIT_8_PLUS, PARTNER_DID_NOT_SIGN_OFF, setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids pairPoints _5C")));
        bids.add(shows(Bid._5D, pairPoints(PAIR_MINOR_GAME), FIT_8_PLUS, PARTNER_DID_NOT_SIGN_OFF, setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids 2 pairPoints _5D")));

        bids.add(shows(Bid._2S, shape(2, 3), partner(isLastBid(Bid._2H)), partner(new Shape.HasMinShape(Suit.Spades, 5)), betterThan(Suit.Spades, Suit.Hearts), setTrumpColor(Suit.Spades), id("CompeteWJ2025.compBids _2S")));
        bids.add(shows(Bid._3S, shape(3, 4), shape(Suit.Hearts, 0, 3), partner(isLastBid(Bid._3H)), partner(new Shape.HasMinShape(Suit.Spades, 4)), betterThan(Suit.Spades, Suit.Hearts), id("CompeteWJ2025.compBids betterThan _3S")));
        bids.add(shows(Bid._3S, shape(2, 3), shape(Suit.Hearts, 0, 2), partner(isLastBid(Bid._3H)), partner(new Shape.HasMinShape(Suit.Spades, 4)), betterThan(Suit.Spades, Suit.Hearts), id("CompeteWJ2025.compBids betterThan _3S")));
        bids.add(shows(Bid._4S, shape(2, 3), shape(Suit.Hearts, 0, 2), partner(isLastBid(Bid._4H)), partner(new Shape.HasMinShape(Suit.Spades, 5)), betterThan(Suit.Spades, Suit.Hearts), setTrumpColor(Suit.Spades), id("CompeteWJ2025.compBids betterThan _4S")));
        bids.add(shows(Bid._4S, shape(3, 4), shape(Suit.Hearts, 0, 3), partner(isLastBid(Bid._4H)), partner(new Shape.HasMinShape(Suit.Spades, 4)), betterThan(Suit.Spades, Suit.Hearts), setTrumpColor(Suit.Spades), id("CompeteWJ2025.compBids betterThan _4S")));

        bids.add(shows(Bid._4S, partner(isLastBid(Bid._4D)), shape(Suit.Diamonds, 2, 3), partner(new Shape.HasMinShape(Suit.Spades, 4)), betterThan(Suit.Spades, Suit.Diamonds), setTrumpColor(Suit.Spades), id("CompeteWJ2025.compBids betterThan(Suit.Diamonds) _4S")));
        bids.add(shows(Bid._4S, partner(isLastBid(Bid._4C)), shape(Suit.Clubs,2, 3), partner(new Shape.HasMinShape(Suit.Spades, 4)), betterThan(Suit.Spades, Suit.Clubs), setTrumpColor(Suit.Spades), id("CompeteWJ2025.compBids betterThan(Suit.Clubs) _4S")));
        bids.add(shows(Bid._4H, partner(isLastBid(Bid._4D)), shape(Suit.Diamonds,2, 3), partner(new Shape.HasMinShape(Suit.Hearts, 4)), betterThan(Suit.Hearts, Suit.Diamonds), setTrumpColor(Suit.Hearts), id("CompeteWJ2025.compBids betterThan(Suit.Diamonds) _4H")));
        bids.add(shows(Bid._4H, partner(isLastBid(Bid._4C)), shape(Suit.Clubs,2, 3), partner(new Shape.HasMinShape(Suit.Hearts, 4)), betterThan(Suit.Hearts, Suit.Clubs), setTrumpColor(Suit.Hearts), id("CompeteWJ2025.compBids  betterThan(Suit.Clubs) _4H")));

        bids.add(shows(Bid._5D, fit(8), partner(isLastBid(Bid._4D)), partner(new Shape.HasMinShape(Suit.Spades, 4)), betterThan(Suit.Diamonds, Suit.Spades), setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids _5D")));
        bids.add(shows(Bid._5D, fit(8), partner(isLastBid(Bid._4D)), partner(new Shape.HasMinShape(Suit.Hearts, 4)), betterThan(Suit.Diamonds, Suit.Hearts), setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids _5D")));
        bids.add(shows(Bid._5C, fit(8), partner(isLastBid(Bid._4C)), partner(new Shape.HasMinShape(Suit.Spades, 4)), betterThan(Suit.Clubs, Suit.Spades), setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids _5C")));
        bids.add(shows(Bid._5C, fit(8), partner(isLastBid(Bid._4C)), partner(new Shape.HasMinShape(Suit.Hearts, 4)), betterThan(Suit.Clubs, Suit.Hearts), setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids _5C")));

        //bids.add(shows(Bid._5C, partner(isLastBid(Bid._4H)), partner(new Shape.HasMinShape(Suit.Hearts, 4)), partner(new Shape.HasMinShape(Suit.Clubs, 6)), betterThan(Suit.Clubs, Suit.Hearts), setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids _5C")));
        //bids.add(shows(Bid._5C, partner(isLastBid(Bid._4S)), partner(new Shape.HasMinShape(Suit.Spades, 4)), partner(new Shape.HasMinShape(Suit.Clubs, 6)), betterThan(Suit.Clubs, Suit.Spades), setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids _5C")));

        bids.add(shows(Bid._3D, partner(isLastBid(Bid._3C)), partner(new Shape.HasMinShape(Suit.Diamonds, 5)), betterThan(Suit.Diamonds, Suit.Clubs), setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids _3D")));
        bids.add(shows(Bid._5D, partner(isLastBid(Bid._5C)), partner(new Shape.HasMinShape(Suit.Diamonds, 5)), betterThan(Suit.Diamonds, Suit.Clubs), setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids _5D")));

        bids.add(shows(Bid._3H, pairHighCardPoints(PAIR_LOW_GAME), shape(7, 13), noFit(), id("CompeteWJ2025.compBids PAIR_GAME _3H")));
        bids.add(shows(Bid._3S, pairHighCardPoints(PAIR_LOW_GAME), shape(7, 13), noFit(), id("CompeteWJ2025.compBids PAIR_GAME _3S")));
        bids.add(shows(Bid._3C, pairHighCardPoints(PAIR_LOW_GAME), shape(7, 13), noFit(), setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids PAIR_GAME _3C")));
        bids.add(shows(Bid._3C, pairHighCardPoints(PAIR_LOW_GAME), shape(6, 13), noFit(), IS_REBID, setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids PAIR_GAME _3C")));
        bids.add(shows(Bid._3D, pairHighCardPoints(PAIR_LOW_GAME), shape(7, 13), noFit(), setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids PAIR_GAME _3D")));

        bids.add(shows(Bid._3NT, BID_18_40, noFit(7), partner(isLastBid(Bid._3H, Bid._3S)), IS_NON_JUMP, othersAtLeast(3), id("CompeteWJ2025.compBids OpeningStrongBidding exit _3NT")));
        bids.add(shows(Bid._3NT, pairHighCardPoints(PAIR_GAME), noFit(7), partner(isLastBid(Bid._3H, Bid._3S)), IS_NON_JUMP, othersAtLeast(3), id("CompeteWJ2025.compBids PAIR_GAME exit _3NT")));
        bids.add(shows(Bid._2NT, noFit(7), partner(isLastBid(Bid._2C, Bid._2D, Bid._2H, Bid._2S)), IS_NON_JUMP, othersAtLeast(3), id("CompeteWJ2025.compBids exit _2NT")));
        bids.add(shows(Bid._5NT, pairHighCardPoints(PAIR_MINOR_GAME), noFit(7), partner(isLastBid(Bid._5C, Bid._5D)), IS_NON_JUMP, othersAtLeast(3), id("CompeteWJ2025.compBids PAIR_MINOR_GAME exit _5NT")));

        bids.add(shows(Bid._3NT, BID_18_40, noFit(7), partner(isLastBid(Bid._3H, Bid._3S)), PAIR_BALANCED, IS_NON_JUMP, id("CompeteWJ2025.compBids OpeningStrongBidding exit _3NT")));
        bids.add(shows(Bid._3NT, pairHighCardPoints(PAIR_GAME), noFit(7), partner(isLastBid(Bid._3H, Bid._3S)), PAIR_BALANCED, IS_NON_JUMP, id("CompeteWJ2025.compBids PAIR_GAME exit _3NT")));
        bids.add(shows(Bid._2NT, noFit(7), partner(isLastBid(Bid._2C, Bid._2D, Bid._2H, Bid._2S)), PAIR_BALANCED, IS_NON_JUMP, id("CompeteWJ2025.compBids exit _2NT")));
        bids.add(shows(Bid._5NT, pairHighCardPoints(PAIR_MINOR_GAME), noFit(7), partner(isLastBid(Bid._5C, Bid._5D)), PAIR_BALANCED, IS_NON_JUMP, id("CompeteWJ2025.compBids PAIR_MINOR_GAME exit _5NT")));

        bids.add(shows(Bid._3C, shape(5, 13), partner(isLastBid(Bid._2NT)), secondSuit(Suit.Clubs, 5), IS_NEW_SUIT, setTrumpColor(Suit.Clubs), id("CompeteWJ2025.compBids _3C")));
        bids.add(shows(Bid._3D, shape(5, 13), partner(isLastBid(Bid._2NT)), secondSuit(Suit.Diamonds, 5), IS_NEW_SUIT, setTrumpColor(Suit.Diamonds), id("CompeteWJ2025.compBids _3D")));
        bids.add(shows(Bid._3H, shape(5, 13), partner(isLastBid(Bid._2NT)), secondSuit(Suit.Hearts, 5), IS_NEW_SUIT, id("CompeteWJ2025.compBids _3H")));
        bids.add(shows(Bid._3S, shape(5, 13), partner(isLastBid(Bid._2NT)), secondSuit(Suit.Spades, 5), IS_NEW_SUIT, id("CompeteWJ2025.compBids _3S")));

        bids.add(shows(Bid._3H, shape(4, 13), partner(isLastBid(Bid._2NT)), NOT_BALANCED, IS_NEW_SUIT, secondSuit(Suit.Hearts, 4), GOOD_PLUS_SUIT, id("CompeteWJ2025.compBids _3H")));
        bids.add(shows(Bid._3S, shape(4, 13), partner(isLastBid(Bid._2NT)), NOT_BALANCED, IS_NEW_SUIT, secondSuit(Suit.Spades, 4), GOOD_PLUS_SUIT, id("CompeteWJ2025.compBids _3S")));

        bids.add(shows(Bid._4H, pairPoints(PAIR_GAME), fit(7), hasShortness(0, 1), partner(isLastBid(Bid._3H)), DECENT_PLUS_SUIT, setTrumpColor(Suit.Hearts), id("CompeteWJ2025.compBids 7 pairPoints PAIR_GAME _4H")));
        bids.add(shows(Bid._4S, pairPoints(PAIR_GAME), fit(7), hasShortness(0, 1), partner(isLastBid(Bid._3S)), DECENT_PLUS_SUIT, setTrumpColor(Suit.Spades), id("CompeteWJ2025.compBids 7 pairPoints PAIR_GAME _4S")));

        bids.add(shows(Bid._3NT, pairHighCardPoints(PAIR_GAME), BALANCED, IS_NON_JUMP, BID_7_49, id("CompeteWJ2025.compBids BALANCED, IS_NON_JUMP _3NT")));
        bids.add(shows(Bid._3NT, pairHighCardPoints(PAIR_GAME), noFit(), IS_NON_JUMP, othersAtLeast(3), id("CompeteWJ2025.compBids pairHighCardPoints(PAIR_GAME), noFit(), IS_NON_JUMP, othersAtLeast(3) _3NT")));
        bids.add(shows(Bid._3NT, pairHighCardPoints(PAIR_GAME), BALANCED, partner(isLastBid(Bid._1NT)), id("CompeteWJ2025.compBids pairHighCardPoints(PAIR_GAME), BALANCED, partner(isLastBid(Bid._1NT)), _3NT")));
        bids.add(shows(Bid._3NT, pairHighCardPoints(PAIR_MINOR_GAME), partner(isLastBid(Bid._2NT)), id("CompeteWJ2025.compBids pairHighCardPoints(PAIR_MINOR_GAME), partner(isLastBid(Bid._2NT)), _3NT")));

        bids.add(shows(Bid._4C, shape(5, 13), shape(Suit.Spades, 0, 1), not(partner(new Shape.HasMinShape(Suit.Spades, 6))), partner(isLastBid(Bid._3S)), id("CompeteWJ2025.compBids exit 2 _4C")));
        bids.add(shows(Bid._4D, shape(5, 13), shape(Suit.Spades, 0, 1), not(partner(new Shape.HasMinShape(Suit.Spades, 6))), partner(isLastBid(Bid._3S)), id("CompeteWJ2025.compBids exit 2 _4D")));
        bids.add(shows(Bid._4C, shape(5, 13), shape(Suit.Hearts, 0, 1), not(partner(new Shape.HasMinShape(Suit.Hearts, 6))), partner(isLastBid(Bid._3H)), id("CompeteWJ2025.compBids exit 2 _4C")));
        bids.add(shows(Bid._4D, shape(5, 13), shape(Suit.Hearts, 0, 1), not(partner(new Shape.HasMinShape(Suit.Hearts, 6))), partner(isLastBid(Bid._3H)), id("CompeteWJ2025.compBids exit 2 _4D")));


        bids.add(partnerBids(RecursionWJ::recursionFindFitGame));

        return bids;
    }

    public static Iterable<CallFeature> compBids(PositionState ps) {
        List<CallFeature> bids = new ArrayList<>();
        for (CallFeature cf : Blackwood102.initiateConvention(ps)) {
            bids.add(cf);
        }
        addCompBids(ps, bids);

        return bids;
    }


    private static void addCompBids(PositionState ps, List<CallFeature> bids) {
        for (CallFeature cf : CompeteWJ.bids(ps)) {
            bids.add(cf);
        }
    }
}
