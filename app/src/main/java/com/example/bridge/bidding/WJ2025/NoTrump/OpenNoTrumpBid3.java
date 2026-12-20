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

public class OpenNoTrumpBid3 extends WJ2025 {

    public static final HandConstraint BID_15_16 = highCardPoints(15, 16);
    public static final HandConstraint BID_15_15 = highCardPoints(15, 15);
    public static final HandConstraint BID_17_17 = highCardPoints(17, 17);

    public static final HandConstraint BID_16_17 = highCardPoints(16, 17);

    public static PositionCalls oneNT_3H_3S_3NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Call.PASS, stopped(Suit.Hearts), id("OpenNoTrumpBid3.oneNT_3H_3S_3NT PASS")),
                shows(Bid._5C, fit(8), id("OpenNoTrumpBid3.oneNT_3H_3S_3NT _5C")),
                shows(Bid._5D, fit(8), id("OpenNoTrumpBid3.oneNT_3H_3S_3NT _5D")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3C_3D_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._5D, id("RespondNoTrumpBid2.oneNT_3C_3D_3H _5D")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3C_3D_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._5D, id("RespondNoTrumpBid2.oneNT_3C_3D_3S _5D")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2C_2D_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 3, 4), setTrumpColor(Suit.Spades), BID_17_17, ruleShow(1), id("RespondNoTrumpBid2.oneNT_2C_2D_3H _4S")),
                shows(Bid._4S, shape(Suit.Spades, 3, 4), setTrumpColor(Suit.Spades), BID_15_16, ruleShow(1), id("RespondNoTrumpBid2.oneNT_2C_2D_3H _4S")),
                shows(Bid._3NT, shape(Suit.Spades, 2, 2), ruleShow(1), id("RespondNoTrumpBid2.oneNT_2C_2D_3H _3NT")),
                properties(new Call[]{Bid._3S}, RespondNoTrumpBid3::oneNT_2C_2D_3H_3S, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2C_2D_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4H, shape(Suit.Hearts, 3, 4), setTrumpColor(Suit.Hearts), ruleShow(1), id("RespondNoTrumpBid2.oneNT_2C_2D_3S _4H")),
                shows(Bid._3NT, shape(Suit.Hearts, 2, 2), shape(Suit.Spades, 2, 3), ruleShow(1), id("RespondNoTrumpBid2.oneNT_2C_2D_3S _3NT")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2C_2H_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4H, BID_15_16, ruleShow(1), note("Cue bid"), id("OpenNoTrumpBid3.oneNT_2C_2H_3S _4H")),

                shows(Bid._4C, BID_17_17, shape(Suit.Clubs, 1, 2), stopped(Suit.Clubs), ruleShow(1), note("Cue bid"), id("RespondNoTrumpBid2.oneNT_2C_2D_3S _4C")),
                shows(Bid._4C, BID_17_17, shape(Suit.Clubs, 0, 0), ruleShow(1), note("Cue bid"), id("RespondNoTrumpBid2.oneNT_2C_2D_3S _4C")),

                shows(Bid._4D, BID_17_17, shape(Suit.Diamonds, 1, 2), stopped(Suit.Diamonds), ruleShow(1), note("Cue bid"), id("RespondNoTrumpBid2.oneNT_2C_2D_3S _4D")),
                shows(Bid._4D, BID_17_17, shape(Suit.Diamonds, 0, 0), ruleShow(1), note("Cue bid"), id("RespondNoTrumpBid2.oneNT_2C_2D_3S _4D")),

                shows(Bid._3NT, ruleShow(1), id("RespondNoTrumpBid2.oneNT_2C_2D_3S _3NT")),

                properties(new Call[]{Bid._3NT}, RespondNoTrumpBid3::oneNT_2C_2H_3S_3NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2C_2H_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Call.PASS, BID_15_15, id("OpenNoTrumpBid3.oneNT_2C_2H_3H _pass")),
                shows(Bid._4H, BID_16_17, id("RespondNoTrumpBid2.oneNT_2C_2H_3H _4H")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2C_2S_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4S, BID_15_16, stopped(Suit.Spades), shape(1,2), ruleShow(1), note("Cue bid"), id("OpenNoTrumpBid3.oneNT_2C_2S_3H _4S")),
                shows(Bid._4S, BID_15_16, shape(0,0), ruleShow(1), note("Cue bid"), id("OpenNoTrumpBid3.oneNT_2C_2S_3H _4S")),

                shows(Bid._4C, BID_17_17, stopped(Suit.Clubs), shape(Suit.Clubs, 1, 2), ruleShow(1), note("Cue bid"), id("RespondNoTrumpBid2.oneNT_2C_2S_3H _4C")),
                shows(Bid._4C, BID_17_17, shape(Suit.Clubs, 0, 0), ruleShow(1), note("Cue bid"), id("RespondNoTrumpBid2.oneNT_2C_2S_3H _4C")),

                shows(Bid._4D, BID_17_17, stopped(Suit.Diamonds), shape(Suit.Diamonds, 1, 2), ruleShow(1), note("Cue bid"), id("RespondNoTrumpBid2.oneNT_2C_2S_3H _4D")),
                shows(Bid._4D, BID_17_17, shape(Suit.Diamonds, 0, 0), ruleShow(1), note("Cue bid"), id("RespondNoTrumpBid2.oneNT_2C_2S_3H _4D")),

                shows(Bid._3NT, ruleShow(1), id("RespondNoTrumpBid2.oneNT_2C_2S_3H _3NT")),

                properties(new Call[]{Bid._3NT}, RespondNoTrumpBid3::oneNT_2C_2S_3H_3NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2C_2S_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Call.PASS, BID_15_15, id("OpenNoTrumpBid3.oneNT_2C_2S_3S _pass")),
                shows(Bid._4S, BID_16_17, id("RespondNoTrumpBid2.oneNT_2C_2S_3S _4S")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
