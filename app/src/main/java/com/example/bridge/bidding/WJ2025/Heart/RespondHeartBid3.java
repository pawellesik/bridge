package com.example.bridge.bidding.WJ2025.Heart;

import com.example.bridge.bidding.Conventions.Blackwood102;
import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ.CompeteWJ;
import com.example.bridge.bidding.WJ.RecursionWJ;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondHeartBid3 extends WJ2025 {

    public static final HandConstraint BID_7_9 = highCardPoints(7, 9);
    public static final HandConstraint BID_7_10 = highCardPoints(7, 10);
    public static final HandConstraint BID_10_12 = highCardPoints(10, 12);
    public static final HandConstraint BID_10_11 = highCardPoints(10, 11);
    public static final HandConstraint BID_8_11 = highCardPoints(8, 11);
    public static final HandConstraint BID_9_11 = highCardPoints(9, 11);
    public static final HandConstraint BID_12_40 = highCardPoints(12, 40);
    public static final HandConstraint BID_13_40 = highCardPoints(13, 40);
    public static final HandConstraint BID_15_40 = highCardPoints(15, 40);
    public static final HandConstraint BID_9_12 = highCardPoints(9, 12);


    public static PositionCalls heart_1S_1NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._3S, shape(6, 13), BID_10_12, ruleShow(1), id("RespondHeartBid2.heart_1S_1NT _3S")),
                shows(Bid._3H, shape(3, 13), BID_10_12, ruleShow(1), id("RespondHeartBid2.heart_1S_1NT _3H")),//to chyba niemozliwe

                shows(Bid._3D, shape(5, 8), shape(Suit.Spades, 5, 8), BID_12_40, ruleShow(1), id("RespondHeartBid2.heart_1S_1NT _3D")),

                shows(Bid._3C, shape(6, 13), shape(Suit.Spades, 4, 13), BID_7_9, ruleShow(1), id("RespondHeartBid2.heart_1S_1NT _3D")),

                shows(Bid._2S, shape(5, 13), BID_7_9, ruleShow(1), id("RespondHeartBid2.heart_1S_1NT _2S")),
                shows(Bid._2H, shape(3, 13), shape(Suit.Spades, 5, 13), BID_7_9, ruleShow(1), id("RespondHeartBid2.heart_1S_1NT _2H")),//to chyba niemozliwe

                shows(Bid._2D, BID_13_40, ruleDescription("Strong checkback"), ruleShow(1), id("RespondHeartBid2.heart_1S_1NT _2D")),
                shows(Bid._2C, BID_10_12, ruleDescription("Weak checkback"), ruleShow(1), id("RespondHeartBid2.heart_1S_1NT _2C")),

                properties(new Call[]{Bid._2C}, OpenHeartBid4::heart_1S_1NT_2C, true),
                properties(new Call[]{Bid._2D}, OpenHeartBid4::heart_1S_1NT_2D, true),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls heart_1S_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._3S, shape(5, 13), BID_12_40, ruleShow(1), id("RespondHeartBid2.heart_1S_2C _3S")),
                shows(Bid._3H, shape(2, 3), BID_9_12, ruleShow(1), id("RespondHeartBid2.heart_1S_2C _3H")),
                shows(Bid._3C, shape(4, 13), BID_9_12, ruleShow(1), id("RespondHeartBid2.heart_1S_2C _3C")),
                shows(Bid._2S, shape(5, 13), BID_9_11, ruleShow(1), id("RespondHeartBid2.heart_1S_2C _2S")),
                shows(Bid._2H, shape(2, 3), BID_7_10, ruleShow(1), id("RespondHeartBid2.heart_1S_2C _2H")),
                shows(Bid._2D, shape(4, 13), BID_12_40, ruleShow(1), id("RespondHeartBid2.heart_1S_2C _2D")),
                shows(Bid._2NT, BALANCED, BID_9_12, ruleShow(1), id("RespondHeartBid2.heart_1S_2C _2NT")),
                shows(Bid._2NT, PAIR_BALANCED, BID_9_12, id("RespondHeartBid2.heart_1S_2C _2NT")),
                properties(new Call[]{Bid._2D}, OpenHeartBid4::heart_1S_2C_2D, false),
                properties(new Call[]{Bid._2H}, OpenHeartBid4::heart_1S_2C_2H, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls heart_1S_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._2NT, BID_15_40, ruleShow(1), id("RespondHeartBid2.heart_1S_2H _2NT")),
                shows(Bid._3S, shape(6, 13), ruleShow(1), BID_12_40, id("RespondHeartBid2.heart_1S_2H _2S")),
                shows(Bid._2S, noFit(), shape(5, 13), ruleShow(1), BID_9_11, DECENT_PLUS_SUIT, id("RespondHeartBid2.heart_1S_2H _2S")),
                properties(new Call[]{Bid._2NT}, OpenHeartBid4::heart_1S_2H_2NT, true),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls heart_1S_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._5C, fit(), setTrumpColor(Suit.Clubs), id("RespondHeartBid2.heart_1S_3C _3S")),
                shows(Bid._3S, shape(5, 13), ruleShow(1), id("RespondHeartBid2.heart_1S_3C _3S")),
                shows(Bid._3H, shape(3, 3), ruleShow(1), id("RespondHeartBid2.heart_1S_3C _3H")),//nigdy nie nastapi
                shows(Bid._3D, shape(4, 13), ruleShow(1), id("RespondHeartBid2.heart_1S_3C _3D")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls heart_1S_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._3S, shape(5, 13), ruleShow(1), id("RespondHeartBid2.heart_1S_3C _3S")),
                shows(Bid._3H, shape(3, 3), ruleShow(1), id("RespondHeartBid2.heart_1S_3C _3H")), //nigdy nie zajdzie
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls heart_1NT_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._2S, shape(Suit.Clubs, 5, 13), BID_10_11, setTrumpColor(Suit.Clubs), ruleShow(1), id("RespondHeartBid2.heart_1S_3C _2S")),
                shows(Bid._3C, shape(4, 13), BID_8_11, setTrumpColor(Suit.Clubs), ruleShow(1), id("RespondHeartBid2.heart_1S_3C _3S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls heart_1NT_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._2S, shape(Suit.Diamonds, 5, 13), BID_10_11, setTrumpColor(Suit.Diamonds), ruleShow(1), id("RespondHeartBid2.heart_1S_3C _2S")),
                shows(Bid._3D, shape(4, 13), BID_8_11, setTrumpColor(Suit.Clubs), ruleShow(1), id("RespondHeartBid2.heart_1S_3C _3S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls heart_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, fit(), setTrumpColor(Suit.Hearts), shape(Suit.Clubs, 5, 13), BID_12_40, ruleShow(1), id("RespondHeartBid2.heart_2C_2D2H _2H")),
                shows(Bid._2H, fit(), setTrumpColor(Suit.Hearts), BID_12_40, ruleShow(1), id("RespondHeartBid2.heart_2C_2D2H _2H")),
                shows(Bid._3C, shape(6, 13), BID_12_40, ruleShow(1), id("RespondHeartBid2.heart_2C_2D2H _3C")),
                shows(Bid._2S, shape(4, 13), ruleShow(1), DECENT_PLUS_SUIT, BID_12_40, id("RespondHeartBid2.heart_2C_2D2H _2NT")),
                shows(Bid._2NT, BID_12_40, ruleShow(1), note("Forcing"), id("RespondHeartBid2.heart_2C_2D2H _2NT")),
                properties(new Call[]{Bid._2NT}, OpenHeartBid4::heart_2C_2D_2NT, true),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls heart_2C_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, fit(), setTrumpColor(Suit.Hearts), shape(Suit.Clubs, 5, 13), ruleShow(1), id("RespondHeartBid2.heart_2C_2H _3H")),
                shows(Bid._3C, shape(6, 13), BID_12_40, ruleShow(1), id("RespondHeartBid2.heart_2C_2D2H _3C")),
                shows(Bid._2S, shape(4, 13), ruleShow(1), BID_12_40, id("RespondHeartBid2.heart_2C_2D2H _2S")),
                shows(Bid._2NT, BID_12_40, ruleShow(1), note("Forcing"), id("RespondHeartBid2.heart_2C_2D2H _2NT")),
                properties(new Call[]{Bid._2NT}, OpenHeartBid4::heart_2C_2H_2NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls heart_2D_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, fit(), setTrumpColor(Suit.Hearts), shape(Suit.Diamonds, 5, 13), ruleShow(1), id("RespondHeartBid2.heart_2D_2H _3H")),
                shows(Bid._3D, shape(6, 13), BID_12_40, ruleShow(1), id("RespondHeartBid2.heart_2D_2H _3D")),
                shows(Bid._2S, shape(4, 13), ruleShow(1), BID_12_40, id("RespondHeartBid2.heart_2D_2H _2S")),
                shows(Bid._2NT, BID_12_40, ruleShow(1), note("Forcing"), id("RespondHeartBid2.heart_2D_2H _2NT")),
                properties(new Call[]{Bid._2NT}, OpenHeartBid4::heart_2D_2H_2NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls heart_2NT_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Call.PASS, id("RespondHeartBid2.heart_2NT_3H _3H"))
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }
}
