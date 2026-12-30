package com.example.bridge.bidding.WJ2025.Spade;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ.CompeteWJ;
import com.example.bridge.bidding.WJ.RecursionWJ;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondSpadeBid3 extends WJ2025 {

    public static final HandConstraint BID_10_11 = highCardPoints(10, 11);
    public static final HandConstraint BID_8_11 = highCardPoints(8, 11);
    public static final HandConstraint BID_12_40 = highCardPoints(12, 40);


    public static PositionCalls spade_1NT_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._2H, shape(Suit.Clubs, 5, 13), BID_10_11, setTrumpColor(Suit.Clubs), ruleShow(1), id("RespondSpadeBid2.spade_1S_3C _2S")),
                shows(Bid._3C, shape(4, 13), BID_8_11, setTrumpColor(Suit.Clubs), ruleShow(1), id("RespondSpadeBid2.spade_1S_3C _3S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls spade_1NT_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._2H, shape(Suit.Diamonds, 5, 13), BID_10_11, setTrumpColor(Suit.Diamonds), ruleShow(1), id("RespondSpadeBid2.spade_1S_3C _2S")),
                shows(Bid._3D, shape(4, 13), BID_8_11, setTrumpColor(Suit.Diamonds), ruleShow(1), id("RespondSpadeBid2.spade_1S_3C _3S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls spade_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, fit(), setTrumpColor(Suit.Spades), shape(Suit.Clubs, 5, 13), BID_12_40, ruleShow(1), id("RespondSpadeBid2.spade_2C_2D2H _2S")),
                shows(Bid._2S, fit(), setTrumpColor(Suit.Spades), BID_12_40, ruleShow(1), id("RespondSpadeBid2.spade_2C_2D2H _2S")),
                shows(Bid._3C, shape(6, 13), BID_12_40, ruleShow(1), id("RespondSpadeBid2.spade_2C_2D2H _3C")),
                shows(Bid._2H, shape(4, 13), ruleShow(1), DECENT_PLUS_SUIT, BID_12_40, id("RespondSpadeBid2.spade_2C_2D2H _2H")),
                shows(Bid._2NT, BID_12_40, ruleShow(1), note("Forcing"), id("RespondSpadeBid2.spade_2C_2D2H _2NT")),
                properties(new Call[]{Bid._2NT}, OpenSpadeBid4::spade_2C_2D_2NT, true),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls spade_2C_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, fit(), setTrumpColor(Suit.Spades), shape(Suit.Clubs, 5, 13), ruleShow(1), id("RespondSpadeBid2.spade_2C_2H _3S")),
                shows(Bid._3C, shape(6, 13), BID_12_40, ruleShow(1), id("RespondSpadeBid2.spade_2C_2D2H _3C")),
                shows(Bid._2NT, BID_12_40, ruleShow(1), note("Forcing"), id("RespondSpadeBid2.spade_2C_2D2H _2NT")),
                properties(new Call[]{Bid._2NT}, OpenSpadeBid4::spade_2C_2S_2NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls spade_2D_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, fit(), setTrumpColor(Suit.Spades), shape(Suit.Diamonds, 5, 13), ruleShow(1), id("RespondSpadeBid2.spade_2D_2H _3S")),
                shows(Bid._3D, shape(6, 13), BID_12_40, ruleShow(1), id("RespondSpadeBid2.spade_2D_2H _3D")),
                shows(Bid._2NT, BID_12_40, ruleShow(1), note("Forcing"), id("RespondSpadeBid2.spade_2D_2H _2NT")),
                properties(new Call[]{Bid._2NT}, OpenSpadeBid4::spade_2D_2H_2NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls spade_2H_3NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4C, ruleShow(1), note("Asking for shortness"), id("RespondSpadeBid2.spade_2H_3NT _4C")),
                properties(new Call[]{Bid._4C}, OpenSpadeBid4::spade_2H_3NT_4C, true)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls spade_2NT_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Call.PASS,  note("Asking for shortness"), id("RespondSpadeBid2.spade_2NT_3S _pass"))
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }
}
