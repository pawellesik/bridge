package com.example.bridge.bidding.WJ2025.NoTrump;

import com.example.bridge.bidding.Conventions.BlackwoodWJ2025;
import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondNoTrumpBid2 extends WJ2025 {
    public static final HandConstraint RESPOND_0_8 = highCardPoints(0, 8);
    public static final HandConstraint RESPOND_7_9 = highCardPoints(7, 9);
    public static final HandConstraint RESPOND_8_9 = highCardPoints(8, 9);
    public static final HandConstraint RESPOND_9_12 = highCardPoints(9, 12);
    public static final HandConstraint RESPOND_9_25 = highCardPoints(9, 25);
    public static final HandConstraint RESPOND_13_25 = highCardPoints(13, 25);
    public static final HandConstraint RESPOND_10_25 = highCardPoints(10, 25);
    public static final HandConstraint RESPOND_15_25 = highCardPoints(15, 25);

    public static PositionCalls oneNT_3H_4NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._5D, betterThan(Suit.Clubs), id("RespondNoTrumpBid2.oneNT_3H_4NT _5D")),
                shows(Bid._5C, betterThan(Suit.Diamonds), id("RespondNoTrumpBid2.oneNT_3H_4NT _5C")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3H_4H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._5D, RESPOND_9_12, betterThan(Suit.Clubs), id("RespondNoTrumpBid2.oneNT_3H_4NT _5D")),
                shows(Bid._5C, RESPOND_9_12, betterThan(Suit.Diamonds), id("RespondNoTrumpBid2.oneNT_3H_4NT _5C")),

                shows(Bid._6D, RESPOND_13_25, betterThan(Suit.Clubs), id("RespondNoTrumpBid2.oneNT_3H_4NT _6D")),
                shows(Bid._6C, RESPOND_13_25, betterThan(Suit.Diamonds), id("RespondNoTrumpBid2.oneNT_3H_4NT _6C")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3H_4C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3H_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3H_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4S, fit(7), id("RespondNoTrumpBid2.oneNT_3S_4NT _4S")),
                shows(Bid._3NT, id("RespondNoTrumpBid2.oneNT_3S_4NT _3NT")),
                properties(new Call[]{Bid._3NT}, OpenNoTrumpBid3::oneNT_3H_3S_3NT, false)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3S_4NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._5D, betterThan(Suit.Clubs), id("RespondNoTrumpBid2.oneNT_3S_4NT _5D")),
                shows(Bid._5C, betterThan(Suit.Diamonds), id("RespondNoTrumpBid2.oneNT_3S_4NT _5C")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3S_4S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._5D, RESPOND_9_12, betterThan(Suit.Clubs), id("RespondNoTrumpBid2.oneNT_3H_4NT _5D")),
                shows(Bid._5C, RESPOND_9_12, betterThan(Suit.Diamonds), id("RespondNoTrumpBid2.oneNT_3H_4NT _5C")),

                shows(Bid._6D, RESPOND_13_25, betterThan(Suit.Clubs), id("RespondNoTrumpBid2.oneNT_3H_4NT _6D")),
                shows(Bid._6C, RESPOND_13_25, betterThan(Suit.Diamonds), id("RespondNoTrumpBid2.oneNT_3H_4NT _6C")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3S_4C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3S_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3D_3NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4D, id("RespondNoTrumpBid1.oneNT_3D_3NT _5D")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3C_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Call.PASS, RESPOND_7_9, id("RespondNoTrumpBid1.oneNT_3D_3NT _pass")),
                shows(Bid._3H, shape(0, 1), RESPOND_10_25, ruleShow(1), id("RespondNoTrumpBid1.oneNT_3C_3D _3H")),
                shows(Bid._3S, shape(0, 1), RESPOND_10_25, ruleShow(1), id("RespondNoTrumpBid1.oneNT_3C_3D _3S")),
                shows(Bid._5D, RESPOND_10_25, ruleShow(1), id("RespondNoTrumpBid1.oneNT_3D_3NT 5D")),

                properties(new Call[]{Bid._3H}, OpenNoTrumpBid3::oneNT_3C_3D_3H, true),
                properties(new Call[]{Bid._3S}, OpenNoTrumpBid3::oneNT_3C_3D_3S, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2S_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3NT, RESPOND_7_9, BALANCED, id("RespondNoTrumpBid1.oneNT_2S_2NT _3NT")),
                shows(Bid._3C, RESPOND_0_8, id("RespondNoTrumpBid1.oneNT_2S_2NT _3C")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2S_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2H_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4S, RESPOND_9_25, id("RespondNoTrumpBid1.oneNT_2S_2NT _4S")),
                shows(Bid._3S, RESPOND_0_8, id("RespondNoTrumpBid1.oneNT_2S_2NT _3S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2H_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2D_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2D_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4H, RESPOND_9_25, id("RespondNoTrumpBid1.oneNT_2S_2NT _4H")),
                shows(Bid._3H, RESPOND_0_8, id("RespondNoTrumpBid1.oneNT_2S_2NT _3H")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3H, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 4, 13), RESPOND_9_25, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2D _3H")),
                shows(Bid._3S, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 4, 13), RESPOND_9_25, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2D _3S")),

                shows(Bid._2S, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 4, 13),  RESPOND_0_8, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2D _2S")),
                shows(Bid._2H, shape(Suit.Spades, 4, 13), shape(Suit.Hearts, 4, 13), RESPOND_0_8, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2D _2H")),

                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), RESPOND_9_25, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), RESPOND_9_25, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2D _3C")),
                shows(Bid._2NT, RESPOND_8_9, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2D _3C")),

                shows(Bid._6NT,  RESPOND_15_25, id("RespondNoTrumpBid1.oneNT_2C_2D _6NT")),
                shows(Bid._3NT,  id("RespondNoTrumpBid1.oneNT_2C_2D _3NT")),

                properties(new Call[]{Bid._3H}, OpenNoTrumpBid3::oneNT_2C_2D_3H, true),
                properties(new Call[]{Bid._3S}, OpenNoTrumpBid3::oneNT_2C_2D_3S, true),
                // properties(new Call[]{Bid._2S}, OpenNoTrump3::oneNT_2C_2D_3S, true), todo ?
                // properties(new Call[]{Bid._2H}, OpenNoTrump3::oneNT_2C_2D_3S, true), todo ?
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2C_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Hearts, 4, 13), RESPOND_10_25, setTrumpColor(Suit.Hearts), ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2H _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 4, 13), RESPOND_8_9, setTrumpColor(Suit.Hearts), ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2H _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 4, 13), RESPOND_9_25, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2H _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 4, 13), RESPOND_9_25, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2H _3C")),
                shows(Bid._2NT, shape(Suit.Spades, 4, 4), RESPOND_8_9, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2H _2NT")),

                properties(new Call[]{Bid._3S}, OpenNoTrumpBid3::oneNT_2C_2H_3S, true),
                properties(new Call[]{Bid._3H}, OpenNoTrumpBid3::oneNT_2C_2H_3H, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2C_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 4, 13), RESPOND_8_9, setTrumpColor(Suit.Spades), ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2S _3S")),
                shows(Bid._3H, shape(Suit.Spades, 4, 13), RESPOND_10_25, setTrumpColor(Suit.Spades), ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2S _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 4, 13), RESPOND_9_25, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2S _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 4, 13), RESPOND_9_25, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2S _3C")),
                shows(Bid._2NT, shape(Suit.Hearts, 4, 4), RESPOND_8_9, ruleShow(1), id("RespondNoTrumpBid1.oneNT_2C_2S _2NT")),
                properties(new Call[]{Bid._3H}, OpenNoTrumpBid3::oneNT_2C_2S_3H, true),
                properties(new Call[]{Bid._3S}, OpenNoTrumpBid3::oneNT_2C_2S_3S, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
