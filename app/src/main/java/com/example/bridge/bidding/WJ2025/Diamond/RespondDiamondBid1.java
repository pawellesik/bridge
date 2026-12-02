package com.example.bridge.bidding.WJ2025.Diamond;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Range;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondDiamondBid1 extends WJ2025 {

    public static final Range RESPOND_8_28 = new Range(7, 28);
    public static final Range RESPOND_7_10 = new Range(7, 10);
    public static final Range RESPOND_11_12 = new Range(11, 12);
    public static final Range RESPOND_13_16 = new Range(13, 16);
    public static final Range RESPOND_13_28 = new Range(13, 28);
    public static final Range RESPOND_12_28 = new Range(12, 28);
    public static final Range RESPOND_7_9 = new Range(7, 9); // oryginalenie jest 5,9
    public static final Range RESPOND_10_11 = new Range(10, 11);
    public static final Range RESPOND_10_28 = new Range(10, 28);

    // =========================================================================
    // WIEDZA PUBLICZNA (PublicHandSummary) W 1. OKRĄŻENIU ODPOWIADAJĄCEGO S (1D)
    // =========================================================================

    //  SEKWENCJA LICYTACJI:
    //  Runda 1: 1D - Pass
    //  -----------------------------------------------------------------------
    //  WIEDZA PUBLICZNA (PublicHandSummary):
    //  * Gracza N (Otwierający 1D) : HCP: 12-17 | Diamonds: 4-13 (lub 4441 z ♣)
    //  -----------------------------------------------------------------------
    public static PositionCalls oneDiamond(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._3NT, shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), highCardPoints(RESPOND_13_16), PAIR_BALANCED, stopped(Suit.Clubs), ruleShow(1), id("RespondDiamondBid1.oneDiamond _3NT")),

                shows(Bid._3H, shape(Suit.Diamonds, 4, 13), shape(Suit.Hearts, 0, 1), setTrumpColor(Suit.Diamonds), highCardPoints(RESPOND_13_16), ruleShow(1), note("(splinter)"), id("RespondDiamondBid1.oneDiamond _3H")),
                shows(Bid._3S, shape(Suit.Diamonds, 4, 13), shape(Suit.Spades, 0, 1), setTrumpColor(Suit.Diamonds), highCardPoints(RESPOND_13_16), ruleShow(1), note("(splinter)"), id("RespondDiamondBid1.oneDiamond _3S")),
                shows(Bid._4C, shape(Suit.Diamonds, 4, 13), shape(Suit.Clubs, 0, 1), setTrumpColor(Suit.Diamonds), highCardPoints(RESPOND_13_16), ruleShow(1), note("(splinter)"), id("RespondDiamondBid1.oneDiamond _4C")),

                shows(Bid._3D, shape(4, 13), shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), highCardPoints(RESPOND_7_9), ruleShow(1), id("RespondDiamondBid1.oneDiamond _3D")),

                shows(Bid._3C, shape(6, 13), highCardPoints(RESPOND_10_11), ruleShow(1), id("RespondDiamondBid1.oneDiamond _3C")),

                shows(Bid._2NT, shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), highCardPoints(RESPOND_11_12), ruleShow(1), id("RespondDiamondBid1.oneDiamond _2NT")),

                shows(Bid._2S, highCardPoints(RESPOND_13_28), shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), ruleShow(1), id("RespondDiamondBid1.oneDiamond _2S")),

                shows(Bid._2H, highCardPoints(RESPOND_7_9), shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 4, 13), ruleShow(1), id("RespondDiamondBid1.oneDiamond _2H")),

                shows(Bid._2D, shape(4, 13), highCardPoints(RESPOND_10_28), setTrumpColor(Suit.Diamonds), ruleShow(1), id("RespondDiamondBid1.oneDiamond _2D")),

                shows(Bid._2C, shape(5, 13), highCardPoints(RESPOND_12_28), ruleShow(1), id("RespondDiamondBid1.oneDiamond _2C")),

                shows(Bid._1NT, shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), highCardPoints(RESPOND_7_10), ruleShow(1), id("RespondDiamondBid1.oneDiamond _1NT")),

                shows(Bid._1H, shape(6, 13), highCardPoints(RESPOND_8_28), id("RespondDiamondBid1.oneDiamond _1H")),
                shows(Bid._1S, shape(6, 13), highCardPoints(RESPOND_8_28), id("RespondDiamondBid1.oneDiamond _1S")),
                shows(Bid._1H, shape(5, 13), highCardPoints(RESPOND_8_28), id("RespondDiamondBid1.oneDiamond _1H")),
                shows(Bid._1S, shape(5, 13), highCardPoints(RESPOND_8_28), id("RespondDiamondBid1.oneDiamond _1S")),
                shows(Bid._1H, shape(4, 13), highCardPoints(RESPOND_8_28), ruleShow(1), id("RespondDiamondBid1.oneDiamond _1H")),
                shows(Bid._1S, shape(4, 13), highCardPoints(RESPOND_8_28), ruleShow(1), id("RespondDiamondBid1.oneDiamond _1S")),

                properties(new Call[]{Bid._1H}, OpenDiamondBid2::diamond_1H, true),
                properties(new Call[]{Bid._1S}, OpenDiamondBid2::diamond_1S, true),
                properties(new Call[]{Bid._1NT}, OpenDiamondBid2::diamond_1NT, false),
                properties(new Call[]{Bid._2C}, OpenDiamondBid2::diamond_2C, true),
                properties(new Call[]{Bid._2D}, OpenDiamondBid2::diamond_2D, true),
                properties(new Call[]{Bid._2H}, OpenDiamondBid2::diamond_2H, true),
                properties(new Call[]{Bid._2S}, OpenDiamondBid2::diamond_2S, true),
                properties(new Call[]{Bid._2NT}, OpenDiamondBid2::diamond_2NT, true),
                properties(new Call[]{Bid._3C}, OpenDiamondBid2::diamond_3C, false),
                properties(new Call[]{Bid._3D}, OpenDiamondBid2::diamond_3D, false),
                properties(new Call[]{Bid._3H}, OpenDiamondBid2::diamond_3H, false),
                properties(new Call[]{Bid._3S}, OpenDiamondBid2::diamond_3S, false),
                properties(new Call[]{Bid._4C}, OpenDiamondBid2::diamond_4C, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
