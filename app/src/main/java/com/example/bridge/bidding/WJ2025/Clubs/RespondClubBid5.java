package com.example.bridge.bidding.WJ2025.Clubs;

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

public class RespondClubBid5 extends WJ2025 {

    public static final HandConstraint BID_0_3 = highCardPoints(0, 3);
    public static final HandConstraint BID_13_15 = highCardPoints(13, 15);
    public static final HandConstraint BID_10_11 = highCardPoints(10, 11);
    public static final HandConstraint BID_11_12 = highCardPoints(11, 12);
    public static final HandConstraint BID_10_12 = highCardPoints(10, 12);
    public static final HandConstraint BID_7_9 = highCardPoints(7, 9);
    public static final HandConstraint BID_14_17 = highCardPoints(14, 17);
    public static final HandConstraint BID_15_17 = highCardPoints(15, 17);
    public static final HandConstraint BID_12_14 = highCardPoints(12, 14);
    public static final HandConstraint BID_12_13 = highCardPoints(12, 13);

    public static PositionCalls oneClub_1H_1S_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, shape5332(), BID_13_15, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _3NT")),//słaby checkback to 10-12, wiec nigdy nie zajdzie
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 4, 4), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 4, 4), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _3C")),
                shows(Bid._2NT, shape(Suit.Hearts, 5, 13), BALANCED, BID_11_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _2NT")),
                shows(Bid._2S, shape(Suit.Spades, 4, 4), BID_10_12, setTrumpColor(Suit.Spades), ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 5), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _2H")),
                shows(Call.PASS, shape(Suit.Diamonds, 5, 13), BID_7_9, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D pass")),//nigdy sie nie wydarzy
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


    public static PositionCalls oneClub_1H_1NT_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, shape5332(), BID_13_15, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _3NT")),//słaby checkback to 10-12, wiec nigdy nie zajdzie
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _3H")),//nigdy nie zajdzie
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 4, 4), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 4, 4), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _3C")),
                shows(Bid._2NT, shape(Suit.Hearts, 5, 13), BALANCED, BID_11_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _2NT")),
                shows(Bid._2S, shape(Suit.Spades, 4, 4), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 5), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _2H")),
                shows(Call.PASS, shape(Suit.Diamonds, 5, 13), BID_7_9, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D pass")),//nigdy sie nie wydarzy
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


    public static PositionCalls oneClub_1S_1NT_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, shape5332(), BID_13_15, ruleShow(1), id("RespondClubBid5.oneClub_1S_1NT_2C_2D _3NT")),//słaby checkback to 10-12, wiec nigdy nie zajdzie
                shows(Bid._3S, shape(Suit.Spades, 6, 13), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1S_1NT_2C_2D _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 4, 4), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1S_1NT_2C_2D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 4, 4), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1S_1NT_2C_2D _3C")),
                shows(Bid._2NT, shape(Suit.Spades, 5, 13), BALANCED, BID_11_12, ruleShow(1), id("RespondClubBid5.oneClub_1S_1NT_2C_2D _2NT")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 4), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1S_1NT_2C_2D _2H")),
                shows(Bid._2S, shape(Suit.Spades, 4, 5), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1S_1NT_2C_2D _2S")),
                shows(Call.PASS, shape(Suit.Diamonds, 5, 13), BID_7_9, ruleShow(1), id("RespondClubBid5.oneClub_1S_1NT_2C_2D pass")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2D_2H_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 6, 13), DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _4D")),//nigdy nie zajdzie
                shows(Bid._4C, shape(Suit.Clubs, 6, 13), DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _4C")),//nigdy nie zajdzie

                shows(Bid._3S, shape(Suit.Spades, 4, 4), ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _3S")),
                shows(Bid._3H, shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _3H")),

                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _3C")),

                shows(Bid._3NT, BALANCED, ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _3NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_2D_2H_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 6, 13), DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _4D")),//nie zajdzie
                shows(Bid._4C, shape(Suit.Clubs, 6, 13), DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _4C")),//nie zajdzie

                shows(Bid._3H, shape(Suit.Hearts, 4, 4), ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _3H")),
                shows(Bid._3S, shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _3S")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _3C")),

                shows(Bid._3NT, BALANCED, ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _3NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    //-----------------------------------------------------------------------------------------------------------------
    //----------------------------------------------- bez rules -------------------------------------------------------
    //-----------------------------------------------------------------------------------------------------------------

    public static PositionCalls oneClub_1D_2NT_3C_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3H")),
                shows(Bid._3S, shape(Suit.Spades, 6, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3H")),
                shows(Bid._3S, shape(Suit.Spades, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3S")),
                shows(Call.PASS, shape(Suit.Diamonds, 6, 13), BID_0_3, id("RespondClubBid5.oneClub_1D_1NT_2C_2D _PASS")),
                shows(Bid._3NT, id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._2H, shape(Suit.Hearts, 6, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3C")),
                shows(Bid._2S, shape(Suit.Spades, 6, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _2H")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _2S")),
                shows(Bid._3D, shape(Suit.Clubs, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3C")),
                shows(Bid._2NT, id("RespondClubBid5.oneClub_1D_1NT_2C_2D _2NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2D_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, fit(8), setTrumpColor(Suit.Spades), id("RespondClubBid5.oneClub_1H_1NT_2D_2NT _3S")),
                shows(Bid._4D, fit(), setTrumpColor(Suit.Diamonds), betterThan(Suit.Diamonds, Suit.Spades), id("RespondClubBid5.oneClub_1H_1S_2D_3D _4D")),
                shows(Bid._3S, fit(), setTrumpColor(Suit.Spades), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3D")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2D_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4D, fit(), setTrumpColor(Suit.Diamonds), betterThan(Suit.Diamonds, Suit.Spades), id("RespondClubBid5.oneClub_1H_1NT_2D_3D _4D")),
                shows(Bid._3S, fit(), setTrumpColor(Suit.Spades), id("RespondClubBid5.oneClub_1H_1NT_2D_3D _3D")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2D_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, fit(8), setTrumpColor(Suit.Spades), id("RespondClubBid5.oneClub_1H_1NT_2D_2NT _3S")),
                shows(Bid._4C, fit(), setTrumpColor(Suit.Clubs), betterThan(Suit.Clubs, Suit.Spades), id("RespondClubBid5.oneClub_1H_1S_2D_3C _4C")),
                shows(Bid._3S, fit(), setTrumpColor(Suit.Spades), id("RespondClubBid5.oneClub_1H_1S_2D_3C _3S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2D_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4C, fit(), setTrumpColor(Suit.Clubs), betterThan(Suit.Clubs, Suit.Spades), id("RespondClubBid5.oneClub_1H_1S_2D_3C _4C")),
                shows(Bid._3S, fit(), setTrumpColor(Suit.Spades), id("RespondClubBid5.oneClub_1H_1S_2D_3C _3S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2D_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, stopped(Suit.Spades), id("RespondClubBid5.oneClub_1H_1NT_2D_2NT _3NT")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), id("RespondClubBid5.oneClub_1H_1NT_2D_2NT _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), id("RespondClubBid5.oneClub_1H_1NT_2D_2NT _3D")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), id("RespondClubBid5.oneClub_1H_1NT_2D_2NT _3H")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2D_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, fit(8), setTrumpColor(Suit.Spades), id("RespondClubBid5.oneClub_1H_1NT_2D_2NT _3S")),
                shows(Bid._3NT, stopped(Suit.Spades), id("RespondClubBid5.oneClub_1H_1NT_2D_2NT _3NT")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), id("RespondClubBid5.oneClub_1H_1NT_2D_2NT _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), id("RespondClubBid5.oneClub_1H_1NT_2D_2NT _3D")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), id("RespondClubBid5.oneClub_1H_1NT_2D_2NT _3H")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_1NT_2D_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, stopped(Suit.Spades), id("RespondClubBid5.oneClub_1S_1NT_2D_2NT _3NT")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), id("RespondClubBid5.oneClub_1S_1NT_2D_2NT _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), id("RespondClubBid5.oneClub_1S_1NT_2D_2NT _3D")),
                shows(Bid._3S, shape(Suit.Spades, 5, 13), id("RespondClubBid5.oneClub_1S_1NT_2D_2NT _3S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

}
