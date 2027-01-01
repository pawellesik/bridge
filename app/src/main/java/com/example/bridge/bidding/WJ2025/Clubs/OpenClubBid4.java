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
import com.example.bridge.bidding.WJ2025.Heart.RespondHeartBid5;
import com.example.bridge.bidding.WJ2025.WJ2025;


public class OpenClubBid4 extends WJ2025 {
    public static final HandConstraint BID_21_22 = highCardPoints(21, 22);
    public static final HandConstraint BID_18_21 = highCardPoints(18, 21);
    public static final HandConstraint BID_12_17 = highCardPoints(12, 17);
    public static final HandConstraint BID_12_14 = highCardPoints(12, 14);
    public static final HandConstraint BID_15_17 = highCardPoints(15, 17);
    public static final HandConstraint BID_18_22 = highCardPoints(18, 22);
    public static final HandConstraint BID_9_11 = highCardPoints(9, 11);
    public static final HandConstraint BID_7_10 = highCardPoints(7, 10);
    public static final HandConstraint BID_13_40 = highCardPoints(13, 40);
    public static final HandConstraint BID_11_40 = highCardPoints(11, 40);
    public static final HandConstraint BID_21_33 = highCardPoints(21, 33);
    public static final HandConstraint BID_22_24 = highCardPoints(22, 24);
    public static final HandConstraint BID_14_17 = highCardPoints(14, 17);
    public static final HandConstraint BID_12_13 = highCardPoints(12, 13);
    public static final HandConstraint BID_12_22 = highCardPoints(12, 22);
    public static final HandConstraint BID_9_12 = highCardPoints(9, 12);

    public static PositionCalls oneClub_1D_1S_1NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, shape(Suit.Spades, 4, 13), shape(Suit.Clubs, 5, 13), BID_21_22, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_1NT _3NT")),
                shows(Bid._3H, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_1NT _3H")),
                shows(Bid._3D, shape(Suit.Spades, 5, 13), shape(Suit.Diamonds, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_1NT _3D")),
                shows(Bid._3C, shape(Suit.Spades, 5, 13), shape(Suit.Clubs, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_1NT _3C")),
                shows(Bid._2NT, shape(Suit.Spades, 4, 4), shape(Suit.Clubs, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_1NT _2NT")),
                shows(Bid._2H, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 4, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_1NT _2H")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_1NT _2S")),
                shows(Bid._2D, shape(Suit.Spades, 4, 13), shape(Suit.Diamonds, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_1NT _2D")),
                shows(Bid._2C, shape(Suit.Spades, 4, 13), shape(Suit.Clubs, 5, 13), BID_12_17, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_1NT _2C")),
                shows(Call.PASS, BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_1NT _PASS")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1S_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 4, 13), setTrumpColor(Suit.Clubs), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _4C")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 4, 13), setTrumpColor(Suit.Clubs), BID_15_17, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _3C")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 13), shape(Suit.Spades, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _2H")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _2S")),
                shows(Bid._2D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 4, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _2D")),
                shows(Call.PASS, BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _PASS")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1S_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 4, 13), setTrumpColor(Suit.Diamonds), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _4C")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _3H")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 4, 13), setTrumpColor(Suit.Diamonds), BID_15_17, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _3D")),//nigdy nie zajdzie
                shows(Bid._2H, shape(Suit.Hearts, 4, 13), shape(Suit.Spades, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _2H")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _2S")),
                shows(Call.PASS, BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _PASS")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1H_1NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, shape(Suit.Hearts, 4, 13), shape(Suit.Clubs, 5, 13), BID_21_22, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_1NT _3NT")), //niemozliwe bo wczresniej da 2H
                shows(Bid._3S, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_1NT _3H")),
                shows(Bid._3D, shape(Suit.Hearts, 5, 13), shape(Suit.Diamonds, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_1NT _3D")),
                shows(Bid._3C, shape(Suit.Hearts, 5, 13), shape(Suit.Clubs, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_1NT _3C")),
                shows(Bid._2NT, shape(Suit.Hearts, 4, 4), shape(Suit.Clubs, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_1NT _2NT")),
                shows(Bid._2S, shape(Suit.Spades, 4, 13), shape(Suit.Hearts, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_1NT _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_1NT _2H")),
                shows(Bid._2D, shape(Suit.Hearts, 4, 13), shape(Suit.Diamonds, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_1NT _2D")),
                shows(Bid._2C, shape(Suit.Hearts, 4, 13), shape(Suit.Clubs, 5, 13), BID_12_17, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_1NT _2C")),
                shows(Call.PASS, BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_1NT _PASS")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1H_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 4, 13), setTrumpColor(Suit.Clubs), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_2C _4C")),
                shows(Bid._3S, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_2C _3S")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_2C _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 4, 13), setTrumpColor(Suit.Clubs), BID_15_17, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_2C _3C")),
                shows(Bid._2S, shape(Suit.Spades, 4, 13), shape(Suit.Hearts, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_2C _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_2C _2H")),
                shows(Bid._2D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 4, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_2C _2D")),
                shows(Call.PASS, BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1D_1H_2C _PASS")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1H_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 4, 13), setTrumpColor(Suit.Diamonds), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _4C")),
                shows(Bid._3S, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _3H")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 4, 13), setTrumpColor(Suit.Diamonds), BID_15_17, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _3D")),//nigdy nie zajdzie
                shows(Bid._2S, shape(Suit.Spades, 4, 13), shape(Suit.Hearts, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _2H")),
                shows(Call.PASS, BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1D_1S_2C _PASS")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._2S, setTrumpColor(Suit.Spades), id("OpenClubBid4.oneClub_1D_1NT_2H _2S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._2H, setTrumpColor(Suit.Hearts), id("OpenClubBid4.oneClub_1D_1NT_2D _2H")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3D, setTrumpColor(Suit.Diamonds), id("OpenClubBid4.oneClub_1D_1NT_3C _3D")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._2D, shape(Suit.Hearts, 2, 3), shape(Suit.Spades, 2, 3), ruleShow(1), id("OpenClubBid4.oneClub_1D_1NT_2C _2D")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 4), ruleShow(1), id("OpenClubBid4.oneClub_1D_1NT_2C _2H")),
                shows(Bid._2S, shape(Suit.Spades, 4, 4), shape(Suit.Hearts, 2, 3), ruleShow(1), id("OpenClubBid4.oneClub_1D_1NT_2C _2S")),
                properties(new Call[]{Bid._2D}, RespondClubBid5::oneClub_1D_1NT_2C_2D, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3C, setTrumpColor(Suit.Clubs), id("OpenClubBid4.oneClub_1D_1NT_2S _3C")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3D, shape(Suit.Hearts, 2, 3), shape(Suit.Spades, 2, 3), ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3C _3D")),
                shows(Bid._3H, shape(Suit.Hearts, 4, 4), ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3C _3H")),
                shows(Bid._3S, shape(Suit.Spades, 4, 4), shape(Suit.Hearts, 2, 3), ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3C _3S")),
                properties(new Call[]{Bid._3D}, RespondClubBid5::oneClub_1D_2NT_3C_3D, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 3, 3), shape(Suit.Spades, 5, 13), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3D _3H")),//wczesniej zostanie zagrany blackwood
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 4, 13), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 4, 13), BID_12_22, ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3D _3C")),
                shows(Bid._2NT, shape(Suit.Hearts, 0, 2), BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3D _2NT")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 0, 2), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 3, 3), BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3D _2H")),
                properties(new Call[]{Bid._3D}, RespondClubBid5::oneClub_1H_1S_2D_3D, false),
                properties(new Call[]{Bid._3C}, RespondClubBid5::oneClub_1H_1S_2D_3C, false),
                properties(new Call[]{Bid._2NT}, RespondClubBid5::oneClub_1H_1S_2D_2NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 4, 4), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_2C _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 4, 4), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_2C _3C")),
                shows(Bid._2NT, shape(Suit.Spades, 4, 4), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_2C _2NT")),
                shows(Bid._2H, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 3, 3), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_2C _2H")),//nie zajdzie bo będzie odwrotka
                shows(Bid._2S, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 0, 2), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_2C _2S")),
                shows(Bid._2D, BID_12_17, ruleShow(1), ruleDescription("Weak checkback respond"), id("OpenClubBid4.oneClub_1H_1S_2C _2D")),
                properties(new Call[]{Bid._2D}, RespondClubBid5::oneClub_1H_1S_2C_2D, false), //+
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


    public static PositionCalls oneClub_1H_1S_1NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._2D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 4, 4), BID_18_21, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_1NT _2D")),
                shows(Bid._2C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 4, 4), shape(Suit.Hearts, 0, 2), BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_1NT _2C")),
                shows(Bid._3NT, shape(Suit.Spades, 4, 4), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_1NT _3NT")),

                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 5, 13), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_1NT _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 5, 13), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_1NT _3C")),

                shows(Bid._2S, shape(Suit.Spades, 5, 13), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_1NT _2S")),

                shows(Bid._3H, shape(Suit.Hearts, 3, 3), BID_15_17, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_1NT _3H")),
                shows(Bid._2NT, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 4, 13), shape(Suit.Hearts, 0, 2), BID_15_17, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_1NT _2NT")),
                shows(Bid._2H, shape(Suit.Hearts, 3, 3), BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_1NT _2H")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


    public static PositionCalls oneClub_1H_1NT_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Call.PASS, id("OpenClubBid4.oneClub_1H_1NT_3C _pass")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_1NT_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Call.PASS, id("OpenClubBid4.oneClub_1S_1NT_3C _pass")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Call.PASS, id("OpenClubBid4.oneClub_1H_1NT_2H _pass")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_1NT_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Call.PASS, id("OpenClubBid4.oneClub_1S_1NT_2S _pass")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 3, 3), BID_14_17, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _2NT")),
                shows(Bid._3D, shape(Suit.Diamonds, 4, 13), shape(Suit.Clubs, 5, 13), BID_15_17, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _3C")),
                shows(Bid._2NT, BALANCED, BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _3C")),
                shows(Bid._2S, shape(Suit.Clubs, 6, 13), BID_15_17, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 3, 3), BID_12_13, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _2h")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 3, 3), BID_14_17, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _3S")),

                shows(Bid._3H, shape(Suit.Hearts, 4, 4), BID_15_17, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 4, 13), shape(Suit.Clubs, 5, 13), BID_15_17, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _3D")),

                shows(Bid._3C, shape(Suit.Clubs, 5, 13), BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _3C")),
                shows(Bid._2NT, BALANCED, BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _3C")),

                shows(Bid._2S, shape(Suit.Spades, 3, 3), BID_12_13, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _2S")),
                shows(Bid._2H, shape(Suit.Clubs, 6, 13), BID_15_17, ruleShow(1), id("OpenClubBid4.oneClub_1H_2C_2NT _2h")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 3, 3), shape(Suit.Spades, 5, 13), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3D _3H")),//wczesniej zostanie zagrany blackwood
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 4, 13), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 4, 13), BID_12_22, ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3D _3C")),
                shows(Bid._2NT, shape(Suit.Hearts, 0, 2), BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3D _2NT")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 0, 2), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 3, 3), BID_12_14, ruleShow(1), id("OpenClubBid4.oneClub_1D_2NT_3D _2H")),
                properties(new Call[]{Bid._3D}, RespondClubBid5::oneClub_1H_1NT_2D_3D, false),
                properties(new Call[]{Bid._3C}, RespondClubBid5::oneClub_1H_1NT_2D_3C, false),
                properties(new Call[]{Bid._2NT}, RespondClubBid5::oneClub_1H_1NT_2D_2NT, false), //+
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_1NT_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 2), ruleShow(1), id("OpenClubBid4.oneClub_1H_1NT_2D _3C")),
                shows(Bid._2NT, shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 2), ruleShow(1), id("OpenClubBid4.oneClub_1H_1NT_2D _2NT")),
                shows(Bid._2S, shape(Suit.Hearts, 0, 3), shape(Suit.Spades, 3, 3), ruleShow(1), id("OpenClubBid4.oneClub_1H_1NT_2D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 4), ruleShow(1), id("OpenClubBid4.oneClub_1H_1NT_2D _2H")),
                properties(new Call[]{Bid._2NT}, RespondClubBid5::oneClub_1S_1NT_2D_2NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 4, 4), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_2C _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 4, 4), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_2C _3C")),
                shows(Bid._2NT, shape(Suit.Spades, 4, 4), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_2C _2NT")),
                shows(Bid._2H, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 3, 3), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_2C _2H")),//nie zajdzie bo będzie odwrotka
                shows(Bid._2S, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 0, 2), BID_18_22, ruleShow(1), id("OpenClubBid4.oneClub_1H_1S_2C _2S")),
                shows(Bid._2D, BID_12_17, ruleShow(1), ruleDescription("Weak checkback respond"), id("OpenClubBid4.oneClub_1H_1S_2C _2D")),
                properties(new Call[]{Bid._2D}, RespondClubBid5::oneClub_1H_1NT_2C_2D, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


    public static PositionCalls oneClub_1S_1NT_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 6, 13), DECENT_PLUS_SUIT, BID_9_11, ruleShow(1), id("OpenClubBid4.oneClub_1S_1NT_2C _3S")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), DECENT_PLUS_SUIT, BID_7_10, ruleShow(1), id("OpenClubBid4.oneClub_1S_1NT_2C _2S")),
                shows(Bid._3C, shape(Suit.Clubs, 4, 13), BID_7_10, ruleShow(1), id("OpenClubBid4.oneClub_1S_1NT_2C _3C")),
                shows(Bid._2NT, BID_7_10, ruleShow(1), id("OpenClubBid4.oneClub_1S_1NT_2C _2NT")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 13), BID_13_40, ruleShow(1), id("OpenClubBid4.oneClub_1S_1NT_2C _2H")),
                shows(Bid._2D, BID_11_40, note("Artificial, forcing for one round"), ruleShow(1), id("OpenClubBid4.oneClub_1S_1NT_2C _2D")),
                properties(new Call[]{Bid._2D}, RespondClubBid5::oneClub_1S_1NT_2C_2D, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2D_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 0, 1), shape(Suit.Hearts, 4, 13), note("Splinter"), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _4D")),
                shows(Bid._4C, shape(Suit.Clubs, 0, 1), shape(Suit.Hearts, 4, 13), note("Splinter"), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _4C")),
                shows(Bid._3S, shape(Suit.Spades, 0, 1), shape(Suit.Hearts, 4, 13), note("Splinter"), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _3H")),
                shows(Bid._3H, shape(Suit.Hearts, 4, 13), setTrumpColor(Suit.Hearts), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 3, 3), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 3, 3), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _3C")),
                shows(Bid._2S, shape(Suit.Spades, 4, 13), shape(Suit.Hearts, 3, 3), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _2S")),
                shows(Bid._2NT, note("Tell me more."), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _3C")),
                properties(new Call[]{Bid._2NT}, RespondClubBid5::oneClub_1H_2D_2H_2NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_2D_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 0, 1), shape(Suit.Spades, 4, 13), note("Splinter"), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _4D")),
                shows(Bid._4C, shape(Suit.Clubs, 0, 1), shape(Suit.Spades, 4, 13), note("Splinter"), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _4C")),
                shows(Bid._4H, shape(Suit.Hearts, 0, 1), shape(Suit.Spades, 4, 13), note("Splinter"), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _4H")),

                shows(Bid._3S, shape(Suit.Spades, 4, 13), setTrumpColor(Suit.Spades), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _3S")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 3, 3), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 3, 3), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _3C")),

                shows(Bid._2S, shape(Suit.Hearts, 4, 13), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _2S")),
                shows(Bid._2NT, note("Tell me more."), ruleShow(1), id("OpenClubBid4.oneClub_1H_2D_2H _3C")),
                properties(new Call[]{Bid._2NT}, RespondClubBid5::oneClub_1S_2D_2H_2NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2NT_3NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 5, 13), BID_21_33, ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4D")),
                shows(Bid._4C, shape(Suit.Clubs, 5, 13), BID_21_33, ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4C")),
                shows(Bid._4NT, BALANCED, BID_22_24, ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_2NT_3NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 5, 13), BID_21_33, ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4D")),
                shows(Bid._4C, shape(Suit.Clubs, 5, 13), BID_21_33, ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4C")),
                shows(Bid._4NT, BALANCED, BID_22_24, ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_3H_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, shape(Suit.Spades, 0, 1), ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _3NT")),
                shows(Bid._4C, shape(Suit.Clubs, 0, 1), ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4C")),
                shows(Bid._4D, shape(Suit.Diamonds, 0, 1), ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4D")),
                shows(Bid._4H, shape(Suit.Diamonds, 2, 13), shape(Suit.Clubs, 2, 13), shape(Suit.Spades, 2, 13), ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4H")),

                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_3S_3NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4C, shape(Suit.Clubs, 0, 1), ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4C")),
                shows(Bid._4D, shape(Suit.Diamonds, 0, 1), ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4D")),
                shows(Bid._4H, shape(Suit.Hearts, 0, 1), ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4H")),
                shows(Bid._4S, shape(Suit.Diamonds, 2, 13), shape(Suit.Clubs, 2, 13), shape(Suit.Hearts, 2, 13), ruleShow(1), id("OpenClubBid4.oneClub_1H_2NT_3NT _4S")),

                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


    //-----------------------------------------------------------------------------------------------------------------
    //----------------------------------------------- bez rules -------------------------------------------------------
    //-----------------------------------------------------------------------------------------------------------------

    public static PositionCalls oneClub_1H_2H_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), id("OpenClubBid4.oneClub_1H_2H_2NT _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), id("OpenClubBid4.oneClub_1H_2H_2NT _3D")),
                shows(Bid._3S, shape(Suit.Spades, 5, 13), id("OpenClubBid4.oneClub_1H_2H_2NT _3S")),
                shows(Bid._3H, shape(Suit.Clubs, 0, 4), shape(Suit.Diamonds, 0, 4), shape(Suit.Spades, 0, 4), id("OpenClubBid4.oneClub_1H_2H_2NT _3H")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_2S_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), id("OpenClubBid4.oneClub_1H_2H_2NT _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), id("OpenClubBid4.oneClub_1H_2H_2NT _3D")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), id("OpenClubBid4.oneClub_1H_2H_2NT _3S")),
                shows(Bid._3S, shape(Suit.Clubs, 0, 4), shape(Suit.Diamonds, 0, 4), shape(Suit.Hearts, 0, 4), id("OpenClubBid4.oneClub_1H_2H_2NT _3S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1S_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3C, shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), betterThan(Suit.Clubs, Suit.Diamonds), id("OpenClubBid4.oneClub_1D_1S_2H _3C")),
                shows(Bid._3D, shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), betterThan(Suit.Diamonds, Suit.Clubs), id("OpenClubBid4.oneClub_1D_1S_2H _3D")),

                shows(Bid._3C, shape(Suit.Clubs, 4, 13), id("OpenClubBid4.oneClub_1D_1S_2H _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 4, 13), id("OpenClubBid4.oneClub_1D_1S_2H _3D")),
                shows(Bid._2S, shape(Suit.Spades, 6, 13), shape(Suit.Clubs, 0, 3), shape(Suit.Diamonds, 0, 3), id("OpenClubBid4.oneClub_1D_1S_2H _2S")),
                shows(Bid._2NT, shape(Suit.Spades, 4, 5), shape(Suit.Clubs, 0, 3), shape(Suit.Diamonds, 0, 3), id("OpenClubBid4.oneClub_1D_1S_2H _2NT")), //nigdy nie zajdzie
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1S_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._5C, shape(Suit.Clubs, 3, 13), setTrumpColor(Suit.Clubs), DECENT_PLUS_SUIT, BID_18_22, id("OpenClubBid4.oneClub_1D_1S_3C _5C")), //fit 9
                shows(Bid._3S, shape(Suit.Spades, 6, 13), shape(Suit.Clubs, 0, 2), id("OpenClubBid4.oneClub_1D_1S_3C _3D")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Clubs, 0, 2), id("OpenClubBid4.oneClub_1D_1S_3C _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Clubs, 0, 2), id("OpenClubBid4.oneClub_1D_1S_3C _3D")),
                shows(Bid._3NT, PAIR_BALANCED, BID_18_22, id("OpenClubBid4.oneClub_1D_1S_2H _3NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1S_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._5D, shape(Suit.Diamonds, 3, 13), setTrumpColor(Suit.Diamonds), DECENT_PLUS_SUIT, BID_18_22, id("OpenClubBid4.oneClub_1D_1S_3D _5C")), //fit 9
                shows(Bid._3S, shape(Suit.Spades, 6, 13), shape(Suit.Diamonds, 0, 2), id("OpenClubBid4.oneClub_1D_1S_3D _3D")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Diamonds, 0, 2), id("OpenClubBid4.oneClub_1D_1S_3D _3H")),
                shows(Bid._3NT, PAIR_BALANCED, BID_18_22, id("OpenClubBid4.oneClub_1D_1S_3D _3NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1H_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3C, shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), betterThan(Suit.Clubs, Suit.Diamonds), id("OpenClubBid4.oneClub_1D_1H_2S _3C")),
                shows(Bid._3D, shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), betterThan(Suit.Diamonds, Suit.Clubs), id("OpenClubBid4.oneClub_1D_1H_2S _3D")),

                shows(Bid._3C, shape(Suit.Clubs, 4, 13), id("OpenClubBid4.oneClub_1D_1H_2S _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 4, 13), id("OpenClubBid4.oneClub_1D_1H_2S _3D")),
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), shape(Suit.Clubs, 0, 3), shape(Suit.Diamonds, 0, 3), id("OpenClubBid4.oneClub_1D_1H_2S _3H")),
                shows(Bid._2NT, shape(Suit.Hearts, 4, 5), shape(Suit.Clubs, 0, 3), shape(Suit.Diamonds, 0, 3), id("OpenClubBid4.oneClub_1D_1H_2S _2NT")), //nigdy nie zajdzie
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1H_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._5C, shape(Suit.Clubs, 3, 13), setTrumpColor(Suit.Clubs), DECENT_PLUS_SUIT, BID_18_22, id("OpenClubBid4.oneClub_1D_1H_3C _5C")), //fit 9
                shows(Bid._3S, shape(Suit.Spades, 6, 13), shape(Suit.Clubs, 0, 2), id("OpenClubBid4.oneClub_1D_1H_3C _3D")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Clubs, 0, 2), id("OpenClubBid4.oneClub_1D_1H_3C _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Clubs, 0, 2), id("OpenClubBid4.oneClub_1D_1H_3C _3D")),
                shows(Bid._3NT, PAIR_BALANCED, BID_18_22, id("OpenClubBid4.oneClub_1D_1H_3C _3NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1H_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._5D, shape(Suit.Diamonds, 3, 13), setTrumpColor(Suit.Diamonds), DECENT_PLUS_SUIT, BID_18_22, id("OpenClubBid4.oneClub_1D_1H_3D _5C")), //fit 9
                shows(Bid._3S, shape(Suit.Spades, 6, 13), shape(Suit.Diamonds, 0, 2), id("OpenClubBid4.oneClub_1D_1H_3D _3D")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Diamonds, 0, 2), id("OpenClubBid4.oneClub_1D_1H_3D _3H")),
                shows(Bid._3NT, PAIR_BALANCED, BID_18_22, id("OpenClubBid4.oneClub_1D_1H_3D _3NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4S, fit(), id("OpenClubBid4.oneClub_1D_2NT_3H _4S")),
                shows(Bid._3S, id("OpenClubBid4.oneClub_1D_2NT_3H _3S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4H, fit(), id("OpenClubBid4.oneClub_1D_2NT_3D _4H")),
                shows(Bid._3H, id("OpenClubBid4.oneClub_1D_2NT_3D _3H")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_4C4D3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4H, shape(Suit.Hearts, 2, 13), id("OpenClubBid4.oneClub_1H_1NT_4C4D3S _4H")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_1NT_4C4D4H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4H, shape(Suit.Spades, 2, 13), id("OpenClubBid4.oneClub_1S_1NT_4C4D4H _4S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

}
