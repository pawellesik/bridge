package com.example.bridge.bidding.WJ2025.NoTrump;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Range;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondNoTrumpBid1 extends WJ2025 {
    public static final Range RESPOND_7_9 = new Range(7, 9);
    public static final Range RESPOND_6_6 = new Range(6, 6);
    public static final Range RESPOND_8_9 = new Range(8, 9);
    public static final Range RESPOND_0_25 = new Range(0, 25);
    public static final Range RESPOND_7_25 = new Range(7, 25);
    public static final Range RESPOND_9_28 = new Range(9, 28);

    public static PositionCalls oneNT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);


        choices.addRules(
                shows(Bid._4D, shape(Suit.Hearts, 6, 13), highCardPoints(RESPOND_8_9), note("Hearts Transfer"), ruleShow(1), id("RespondNoTrumpBid1.oneNT _4D")),
                shows(Bid._4D, shape(Suit.Hearts, 7, 13), highCardPoints(RESPOND_6_6), note("Hearts Transfer"), ruleShow(1), id("RespondNoTrumpBid1.oneNT _4D")),

                shows(Bid._4H, shape(Suit.Spades, 6, 13), highCardPoints(RESPOND_8_9), note("Spades Transfer"), ruleShow(1), id("RespondNoTrumpBid1.oneNT _4D")),
                shows(Bid._4H, shape(Suit.Spades, 7, 13), highCardPoints(RESPOND_6_6), note("Spades Transfer"), ruleShow(1), id("RespondNoTrumpBid1.oneNT _4D")),

                shows(Bid._3S, shape(0, 1), shape(Suit.Diamonds, 4, 13), shape(Suit.Clubs, 5, 13), highCardPoints(RESPOND_9_28), ruleShow(1), id("RespondNoTrumpBid1.oneNT _3S")),
                shows(Bid._3S, shape(0, 1), shape(Suit.Diamonds, 5, 13), shape(Suit.Clubs, 4, 13), highCardPoints(RESPOND_9_28), ruleShow(1), id("RespondNoTrumpBid1.oneNT _3S")),
                shows(Bid._3H, shape(0, 1), shape(Suit.Diamonds, 4, 13), shape(Suit.Clubs, 5, 13), highCardPoints(RESPOND_9_28), ruleShow(1), id("RespondNoTrumpBid1.oneNT _3H")),
                shows(Bid._3H, shape(0, 1), shape(Suit.Diamonds, 5, 13), shape(Suit.Clubs, 4, 13), highCardPoints(RESPOND_9_28), ruleShow(1), id("RespondNoTrumpBid1.oneNT _3H")),

                shows(Bid._2H, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 0, 3), highCardPoints(RESPOND_0_25), note("Spades Transfer"), ruleShow(1), id("RespondNoTrumpBid1.oneNT _2H")),
                shows(Bid._2D, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 0, 3), highCardPoints(RESPOND_0_25), note("Hearts Transfer"), ruleShow(1), id("RespondNoTrumpBid1.oneNT _2D")),

                shows(Bid._2C, shape(Suit.Hearts, 4, 13), highCardPoints(RESPOND_7_25), note("Stayman"), ruleShow(1), id("RespondNoTrumpBid1.oneNT _2C")),
                shows(Bid._2C, shape(Suit.Spades, 4, 13), highCardPoints(RESPOND_7_25), note("Stayman"), ruleShow(1), id("RespondNoTrumpBid1.oneNT _2C")),

                shows(Bid._2S, shape(Suit.Clubs, 6, 13), highCardPoints(RESPOND_0_25), note("Clubs Transfer"), ruleShow(1), id("RespondNoTrumpBid1.oneNT _2S")),
                shows(Bid._3D, shape(6, 13), highCardPoints(RESPOND_7_9), ruleShow(1), id("RespondNoTrumpBid1.oneNT _3D")),
                shows(Bid._3C, shape(Suit.Diamonds, 5, 13), highCardPoints(RESPOND_0_25), note("Diamonds Transfer"), ruleShow(1), id("RespondNoTrumpBid1.oneNT _3C")),

                shows(Bid._2NT, highCardPoints(RESPOND_8_9), shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), ruleShow(1), id("RespondNoTrumpBid1.oneNT _2NT")),

                properties(new Call[]{Bid._4D}, OpenNoTrumpBid2::oneNT_4D, true),
                properties(new Call[]{Bid._4H}, OpenNoTrumpBid2::oneNT_4H, true),

                properties(new Call[]{Bid._3H}, OpenNoTrumpBid2::oneNT_3H, true),
                properties(new Call[]{Bid._3S}, OpenNoTrumpBid2::oneNT_3S, true),

                properties(new Call[]{Bid._3D}, OpenNoTrumpBid2::oneNT_3D, true),
                properties(new Call[]{Bid._3C}, OpenNoTrumpBid2::oneNT_3C, true),

                properties(new Call[]{Bid._2NT}, OpenNoTrumpBid2::oneNT_2NT, false),
                properties(new Call[]{Bid._2S}, OpenNoTrumpBid2::oneNT_2S, true),
                properties(new Call[]{Bid._2H}, OpenNoTrumpBid2::oneNT_2H, true),
                properties(new Call[]{Bid._2D}, OpenNoTrumpBid2::oneNT_2D, true),
                properties(new Call[]{Bid._2C}, OpenNoTrumpBid2::oneNT_2C, true),

                partnerBids(RecursionWJ2025::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
