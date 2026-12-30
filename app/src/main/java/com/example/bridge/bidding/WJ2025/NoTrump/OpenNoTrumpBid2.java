package com.example.bridge.bidding.WJ2025.NoTrump;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ.CompeteWJ;
import com.example.bridge.bidding.WJ.RecursionWJ;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class OpenNoTrumpBid2 extends WJ2025 {

    public static final HandConstraint BID_17_17 = highCardPoints(17, 17);
    public static final HandConstraint BID_15_16 = highCardPoints(15, 16);
    public static PositionCalls oneNT_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4H, setTrumpColor(Suit.Hearts), ruleShow(1), note("Transfer"), id("RespondNoTrumpBid1.oneNT_4D _4H")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_4H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4S, setTrumpColor(Suit.Spades), ruleShow(1), note("Transfer"), id("RespondNoTrumpBid1.oneNT_4H _4S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4H, BID_17_17, decentPlusSuit(Suit.Diamonds), shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), shape(Suit.Hearts, 0, 3), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3H _4H")),
                shows(Bid._4H, BID_17_17, decentPlusSuit(Suit.Clubs), shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), shape(Suit.Hearts, 0, 3), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3H _4H")),

                shows(Bid._4NT, shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3H _4NT")),

                shows(Bid._4C, fit(), DECENT_PLUS_SUIT, setTrumpColor(Suit.Clubs), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3H _4C")),
                shows(Bid._4D, fit(), DECENT_PLUS_SUIT, setTrumpColor(Suit.Diamonds), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3H _4D")),

                shows(Bid._3NT, stopped(Suit.Hearts), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3H _3NT")),

                shows(Bid._3S, shape(4, 4), DECENT_PLUS_SUIT, ruleShow(1), id("RespondNoTrumpBid1.oneNT_3H _3S")),

                properties(new Call[]{Bid._4NT}, RespondNoTrumpBid3::oneNT_3H_4NT, true),
                properties(new Call[]{Bid._4H}, RespondNoTrumpBid3::oneNT_3H_4H, true),
                properties(new Call[]{Bid._4C}, RespondNoTrumpBid3::oneNT_3H_4C, true),
                properties(new Call[]{Bid._4D}, RespondNoTrumpBid3::oneNT_3H_4D, true),
                properties(new Call[]{Bid._3S}, RespondNoTrumpBid3::oneNT_3H_3S, true),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4S, BID_17_17, decentPlusSuit(Suit.Diamonds), shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), shape(Suit.Spades, 0, 3), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3S _4S")),
                shows(Bid._4S, BID_17_17, decentPlusSuit(Suit.Clubs), shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), shape(Suit.Spades, 0, 3), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3S _4S")),

                shows(Bid._4NT, shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3H _4NT")),

                shows(Bid._4C, fit(), DECENT_PLUS_SUIT, setTrumpColor(Suit.Clubs), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3H _4C")),
                shows(Bid._4D, fit(), DECENT_PLUS_SUIT, setTrumpColor(Suit.Diamonds), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3H _4D")),

                shows(Bid._3NT, stopped(Suit.Spades), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3S _3NT")),

                properties(new Call[]{Bid._4NT}, RespondNoTrumpBid3::oneNT_3S_4NT, true),
                properties(new Call[]{Bid._4S}, RespondNoTrumpBid3::oneNT_3S_4S, true),
                properties(new Call[]{Bid._4C}, RespondNoTrumpBid3::oneNT_3S_4C, true),
                properties(new Call[]{Bid._4D}, RespondNoTrumpBid3::oneNT_3S_4D, true),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


    public static PositionCalls oneNT_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, shape(Suit.Diamonds, 4, 13), setTrumpColor(Suit.Diamonds), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3D _3NT")),
                shows(Bid._3NT, shape(Suit.Diamonds, 3, 13), decentPlusSuit(Suit.Diamonds), setTrumpColor(Suit.Diamonds), ruleShow(1), id("RespondNoTrumpBid1.oneNT_3D _3NT")),
                shows(Call.PASS, ruleShow(1), id("RespondNoTrumpBid1.oneNT_3D _pass")),

                properties(new Call[]{Bid._3NT}, RespondNoTrumpBid3::oneNT_3D_3NT, true),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3D, setTrumpColor(Suit.Diamonds), ruleShow(1), note("Transfer"), id("RespondNoTrumpBid1.oneNT_3C _3D")),
                properties(new Call[]{Bid._3D}, RespondNoTrumpBid3::oneNT_3C_3D, true),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._2NT, shape(Suit.Clubs, 3, 4), BID_17_17, setTrumpColor(Suit.Clubs), ruleShow(1), id("OpenNoTrumpBid2.oneNT_2S _2NT")),
                shows(Bid._3C, BID_15_16, setTrumpColor(Suit.Clubs), ruleShow(1), note("Transfer"), id("OpenNoTrumpBid2.oneNT_2S _3C")),
                properties(new Call[]{Bid._2NT}, RespondNoTrumpBid3::oneNT_2S_2NT, true),
                properties(new Call[]{Bid._3C}, RespondNoTrumpBid3::oneNT_2S_3C, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //3S// nigdy nie wystapi
                shows(Bid._2NT, shape(Suit.Spades, 3, 4), BID_17_17, setTrumpColor(Suit.Spades), ruleShow(1), id("OpenNoTrumpBid2.oneNT_2H _2NT")),
                shows(Bid._2S,  BID_15_16, setTrumpColor(Suit.Spades), ruleShow(1), note("Transfer"), id("OpenNoTrumpBid2.oneNT_2H _2S")),
                properties(new Call[]{Bid._2NT}, RespondNoTrumpBid3::oneNT_2H_2NT, true),
                properties(new Call[]{Bid._2S}, RespondNoTrumpBid3::oneNT_2H_2S, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._2NT, shape(Suit.Hearts, 3, 4), BID_17_17, setTrumpColor(Suit.Hearts), ruleShow(1), id("OpenNoTrumpBid2.oneNT_2H _2NT")),
                shows(Bid._2H, BID_15_16, setTrumpColor(Suit.Hearts), ruleShow(1), note("Transfer"), id("OpenNoTrumpBid2.oneNT_2D _2H")),
                properties(new Call[]{Bid._2NT}, RespondNoTrumpBid3::oneNT_2D_2NT, true),
                properties(new Call[]{Bid._2H}, RespondNoTrumpBid3::oneNT_2D_2H, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._2D, shape(Suit.Hearts, 2,3), shape(Suit.Spades, 2,3), ruleShow(1), id("OpenNoTrumpBid2.oneNT_2C _2D")),
                shows(Bid._2H, shape(Suit.Hearts, 4,4), ruleShow(1), id("OpenNoTrumpBid2.oneNT_2C _2H")),
                shows(Bid._2S, shape(Suit.Spades, 4,4), shape(Suit.Hearts, 2,3), ruleShow(1), id("OpenNoTrumpBid2.oneNT_2C _2H")),
                properties(new Call[]{Bid._2D}, RespondNoTrumpBid3::oneNT_2C_2D, false),
                properties(new Call[]{Bid._2H}, RespondNoTrumpBid3::oneNT_2C_2H, false),
                properties(new Call[]{Bid._2S}, RespondNoTrumpBid3::oneNT_2C_2S, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }
}
