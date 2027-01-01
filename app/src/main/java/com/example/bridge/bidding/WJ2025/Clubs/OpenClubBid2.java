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

public class OpenClubBid2 extends WJ2025 {

    public static final HandConstraint BID_22_40 = highCardPoints(22, 40);
    public static final HandConstraint BID_18_40 = highCardPoints(18, 40);
    public static final HandConstraint BID_18_22 = highCardPoints(18, 22);
    public static final HandConstraint BID_21_23 = highCardPoints(21, 23);
    public static final HandConstraint BID_21_22 = highCardPoints(21, 22);
    public static final HandConstraint BID_12_17 = highCardPoints(12, 17);
    public static final HandConstraint BID_18_20 = highCardPoints(18, 20);
    public static final HandConstraint BID_18_21 = highCardPoints(18, 21);
    public static final HandConstraint BID_12_21 = highCardPoints(12, 21);
    public static final HandConstraint BID_15_17 = highCardPoints(15, 17);
    public static final HandConstraint BID_12_14 = highCardPoints(12, 14);
    public static final HandConstraint BID_12_40 = highCardPoints(12, 40);
    public static final HandConstraint BID_20_21 = highCardPoints(20, 21);
    public static final HandConstraint BID_13_14 = highCardPoints(13, 14);
    public static final HandConstraint BID_18_19 = highCardPoints(18, 19);
    public static final HandConstraint BID_15_40 = highCardPoints(15, 40);
    public static final HandConstraint BID_12_13 = highCardPoints(12, 13);

    public static PositionCalls oneClub_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_3D _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_3D _3H")),
                shows(Bid._3NT, BID_15_17, ruleShow(1), id("OpenClubBid2.oneClub_3D _3NT")),
                shows(Call.PASS, BID_12_14, ruleShow(1), id("OpenClubBid2.oneClub_3D _pass")),
                properties(new Call[]{Bid._3H}, RespondClubBid3::oneClub_3D_3H, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_3C _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_3C _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_3C _3D")),
                shows(Bid._3NT, BID_15_17, ruleShow(1), id("OpenClubBid2.oneClub_3C _3NT")),
                shows(Call.PASS, BID_12_14, ruleShow(1), id("OpenClubBid2.oneClub_3C _pass")),
                properties(new Call[]{Bid._3H}, RespondClubBid3::oneClub_3C_3H, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4NT, BALANCED, BID_20_21, ruleShow(1), id("OpenClubBid2.oneClub_2NT _4NT")),
                shows(Bid._3NT, BALANCED, BID_13_14, ruleShow(1), id("OpenClubBid2.oneClub_2NT _3NT")),
                shows(Bid._3NT, BALANCED, BID_18_19, ruleShow(1), id("OpenClubBid2.oneClub_2NT _3NT")),
                shows(Bid._3S, shape(Suit.Spades, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2NT _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2NT _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2NT _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), BID_15_40, ruleShow(1), id("OpenClubBid2.oneClub_2NT _3D")),
                shows(Call.PASS, BID_12_13, ruleShow(1), id("OpenClubBid2.oneClub_2NT _pass")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3NT, BID_12_14, ruleShow(1), id("OpenClubBid2.oneClub_2S _3NT")),
                shows(Bid._3S, shape(Suit.Spades, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2S _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2S _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2S _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), BID_12_40, ruleShow(1), id("OpenClubBid2.oneClub_2S _3C")),
                shows(Bid._2NT, BALANCED, BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2S _2NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 3, 13), BID_15_17, ruleShow(1), id("OpenClubBid2.oneClub_2H _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 4, 13), BID_15_17, ruleShow(1), id("OpenClubBid2.oneClub_2H _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 0, 3), shape(Suit.Spades, 0, 2), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2H _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 0, 3), shape(Suit.Spades, 0, 2), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2H _3C")),
                shows(Bid._2NT, BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2H _2NT")),
                shows(Call.PASS, shape(Suit.Hearts, 3, 3), shape(Suit.Spades, 0, 2), BID_12_14, setTrumpColor(Suit.Hearts), ruleShow(1), id("OpenClubBid2.oneClub_2H _pass")),
                shows(Call.PASS, shape(Suit.Hearts, 4, 13), BID_12_14, setTrumpColor(Suit.Hearts), ruleShow(1), id("OpenClubBid2.oneClub_2H _pass")),
                shows(Call.PASS, betterThan(Suit.Hearts, Suit.Spades), BID_12_14, setTrumpColor(Suit.Hearts), ruleShow(1), id("OpenClubBid2.oneClub_2H _pass")),
                shows(Bid._2S, betterThan(Suit.Spades, Suit.Hearts), setTrumpColor(Suit.Spades), BID_12_14, ruleShow(1), id("OpenClubBid2.oneClub_2H _2S")),
                properties(new Call[]{Bid._2NT}, RespondClubBid3::oneClub_2H_2NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 0, 1), shape(Suit.Diamonds, 3, 13), BID_15_17, setTrumpColor(Suit.Diamonds), note("Splinter"), ruleShow(1), id("OpenClubBid2.oneClub_2D _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 0, 1), shape(Suit.Diamonds, 3, 13), BID_15_17, setTrumpColor(Suit.Diamonds), note("Splinter"), ruleShow(1), id("OpenClubBid2.oneClub_2D _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 3, 13), shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), BID_12_40, setTrumpColor(Suit.Diamonds), ruleShow(1), id("OpenClubBid2.oneClub_2D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Diamonds, 0, 2), BID_12_40, ruleShow(1), id("OpenClubBid2.oneClub_2D _3C")),
                shows(Bid._2NT, shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), BALANCED, BID_12_40, ruleShow(1), id("OpenClubBid2.oneClub_2D _2NT")),
                shows(Bid._2S, shape(Suit.Spades, 4, 13), BID_12_40, betterThan(Suit.Spades, Suit.Hearts), ruleShow(1), id("OpenClubBid2.oneClub_2C _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 13), BID_12_40, betterThan(Suit.Hearts, Suit.Spades), ruleShow(1), id("OpenClubBid2.oneClub_2C _2H")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 0, 1), shape(Suit.Clubs, 3, 13), BID_15_17, setTrumpColor(Suit.Clubs), note("Splinter"), ruleShow(1), id("OpenClubBid2.oneClub_2C _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 0, 1), shape(Suit.Clubs, 3, 13), BID_15_17, setTrumpColor(Suit.Clubs), note("Splinter"), ruleShow(1), id("OpenClubBid2.oneClub_2C _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 0, 1), shape(Suit.Clubs, 3, 13), BID_15_17, setTrumpColor(Suit.Clubs), note("Splinter"), ruleShow(1), id("OpenClubBid2.oneClub_2C _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 4, 13), BID_12_14, setTrumpColor(Suit.Clubs), ruleShow(1), id("OpenClubBid2.oneClub_2C _3C")),
                shows(Bid._2NT, BALANCED, BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2C _2NT")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2C _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_2C _2H")),
                shows(Bid._2D, BALANCED, BID_12_14, ruleShow(1), id("OpenClubBid2.oneClub_2C _2D")),

                properties(new Call[]{Bid._2D}, RespondClubBid3::oneClub_2C_2D, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_1NT _3C")),
                shows(Bid._2NT, shape(Suit.Clubs, 5, 13), NOT_BALANCED, BID_15_17, ruleShow(1), id("OpenClubBid2.oneClub_1NT _2NT")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_1NT _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_1NT _2H")),
                shows(Bid._2D, shape(Suit.Diamonds, 5, 13), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_1NT _2D")),
                shows(Bid._2C, shape(Suit.Clubs, 5, 13), BID_12_14, ruleShow(1), id("OpenClubBid2.oneClub_1NT _2C")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._2D, shape(Suit.Spades, 3, 13), BID_18_40, note("Odwrotka"), setTrumpColor(Suit.Spades), ruleShow(1), id("OpenClubBid2.oneClub_1S _2D")),

                shows(Bid._3NT, shape(Suit.Clubs, 7, 13), GOOD_PLUS_SUIT, stopped(Suit.Diamonds), ruleShow(1), id("OpenClubBid2.oneClub_1S _3NT")),
                shows(Bid._3NT, shape(Suit.Clubs, 7, 13), GOOD_PLUS_SUIT, stopped(Suit.Hearts), ruleShow(1), id("OpenClubBid2.oneClub_1S _3NT")),

                shows(Bid._3H, shape(Suit.Hearts, 0, 1), shape(Suit.Spades, 4, 13), setTrumpColor(Suit.Spades), BID_15_17, note("Splinter"), ruleShow(1), id("OpenClubBid2.oneClub_1S _3H")),
                shows(Bid._4D, shape(Suit.Diamonds, 0, 1), shape(Suit.Spades, 4, 13), setTrumpColor(Suit.Spades), BID_15_17, note("Splinter"), ruleShow(1), id("OpenClubBid2.oneClub_1S _4D")),

                shows(Bid._3S, shape(Suit.Spades, 4, 13), setTrumpColor(Suit.Spades), BID_15_17, ruleShow(1), id("OpenClubBid2.oneClub_1S _3S")),
                shows(Bid._3S, shape(Suit.Spades, 4, 13), shape(Suit.Clubs, 5, 13), setTrumpColor(Suit.Spades), BID_12_17, ruleShow(1), id("OpenClubBid2.oneClub_1S _3S")),

                shows(Bid._3D, shape(Suit.Diamonds, 6, 13), shape(Suit.Spades, 0, 3), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_1S _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 6, 13), shape(Suit.Spades, 0, 3), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_1S _3D")),
                shows(Bid._2NT, shape(Suit.Spades, 0, 3), shape(Suit.Spades, 0, 3), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_1S _2NT")),

                shows(Bid._2S, shape(Suit.Spades, 4, 4), BID_12_14, setTrumpColor(Suit.Spades), ruleShow(1), id("OpenClubBid2.oneClub_1S _2S")),
                shows(Bid._2C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 0, 3), shape(Suit.Spades, 0, 3), BID_12_17, DECENT_PLUS_SUIT, ruleShow(1), id("OpenClubBid2.oneClub_1S _2C")),
                shows(Bid._1NT, shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), BID_12_14, ruleShow(1), id("OpenClubBid2.oneClub_1S _1NT")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 13), shape(Suit.Spades, 0, 3), BID_12_40, ruleShow(1), id("OpenClubBid2.oneClub_1S _2H")),

                properties(new Call[]{Bid._3H}, RespondClubBid3::oneClub_1S_3S, false),
                properties(new Call[]{Bid._2NT}, RespondClubBid3::oneClub_1S_2NT, false),
                properties(new Call[]{Bid._2S}, RespondClubBid3::oneClub_1S_2S, false),

                properties(new Call[]{Bid._2H}, RespondClubBid3::oneClub_1S_2H, false),
                properties(new Call[]{Bid._2D}, RespondClubBid3::oneClub_1S_2D, false),
                properties(new Call[]{Bid._2C}, RespondClubBid3::oneClub_1S_2C, false),
                properties(new Call[]{Bid._1NT}, RespondClubBid3::oneClub_1S_1NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._2D, shape(Suit.Hearts, 3, 13), BID_18_40, setTrumpColor(Suit.Hearts), note("Odwrotka"), ruleShow(1), id("OpenClubBid2.oneClub_1H _2H")),

                shows(Bid._3NT, shape(Suit.Clubs, 7, 13), GOOD_PLUS_SUIT, stopped(Suit.Diamonds), ruleShow(1), id("OpenClubBid2.oneClub_1H _3NT")),
                shows(Bid._3NT, shape(Suit.Clubs, 7, 13), GOOD_PLUS_SUIT, stopped(Suit.Spades), ruleShow(1), id("OpenClubBid2.oneClub_1H _3NT")),

                shows(Bid._3S, shape(Suit.Spades, 0, 1), shape(Suit.Hearts, 4, 13), setTrumpColor(Suit.Hearts), BID_15_17, note("Splinter"), ruleShow(1), id("OpenClubBid2.oneClub_1H _3S")),
                shows(Bid._4D, shape(Suit.Diamonds, 0, 1), shape(Suit.Hearts, 4, 13), setTrumpColor(Suit.Hearts), BID_15_17, note("Splinter"), ruleShow(1), id("OpenClubBid2.oneClub_1H _4D")),
                shows(Bid._3H, shape(Suit.Hearts, 4, 13), setTrumpColor(Suit.Hearts), BID_15_17, ruleShow(1), id("OpenClubBid2.oneClub_1H _3H")),
                shows(Bid._3H, shape(Suit.Hearts, 4, 13), shape(Suit.Clubs, 5, 13), setTrumpColor(Suit.Hearts), BID_12_17, ruleShow(1), id("OpenClubBid2.oneClub_1H _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 6, 13), shape(Suit.Hearts, 0, 3), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_1H _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 6, 13), shape(Suit.Hearts, 0, 3), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_1H _3D")),
                shows(Bid._2NT, shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), BID_18_40, ruleShow(1), id("OpenClubBid2.oneClub_1H _2NT")),

                shows(Bid._2S, shape(Suit.Spades, 6, 13), BID_18_40, DECENT_PLUS_SUIT, ruleShow(1), id("OpenClubBid2.oneClub_1H _2S")),

                shows(Bid._2H, shape(Suit.Hearts, 4, 4), BID_12_14, setTrumpColor(Suit.Hearts), ruleShow(1), id("OpenClubBid2.oneClub_1H _2H")),
                shows(Bid._2C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), BID_12_17, DECENT_PLUS_SUIT, ruleShow(1), id("OpenClubBid2.oneClub_1H _2C")),
                shows(Bid._1NT, shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), BID_12_14, ruleShow(1), id("OpenClubBid2.oneClub_1H _1NT")),
                shows(Bid._1S, shape(Suit.Spades, 4, 13), shape(Suit.Hearts, 0, 3), BID_12_40, ruleShow(1), id("OpenClubBid2.oneClub_1H _1S")),

                properties(new Call[]{Bid._3H}, RespondClubBid3::oneClub_1H_3H, false),
                properties(new Call[]{Bid._2NT}, RespondClubBid3::oneClub_1H_2NT, false),
                properties(new Call[]{Bid._2S}, RespondClubBid3::oneClub_1H_2S, false),
                properties(new Call[]{Bid._2H}, RespondClubBid3::oneClub_1H_2H, false),
                properties(new Call[]{Bid._2D}, RespondClubBid3::oneClub_1H_2D, false),
                properties(new Call[]{Bid._2C}, RespondClubBid3::oneClub_1H_2C, false), // in
                properties(new Call[]{Bid._1NT}, RespondClubBid3::oneClub_1H_1NT, false),//+
                properties(new Call[]{Bid._1S}, RespondClubBid3::oneClub_1H_1S, true), //+
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4C, shape(Suit.Clubs, 5, 13), shape(Suit.Diamonds, 5, 13), BID_22_40, ruleShow(1), id("OpenClubBid2.oneClub_1D _4C")),
                shows(Bid._3S, shape(Suit.Spades, 5, 13), shape(Suit.Clubs, 5, 13), BID_22_40, ruleShow(1), id("OpenClubBid2.oneClub_1D _3S")),
                shows(Bid._3S, shape(Suit.Spades, 5, 13), shape(Suit.Diamonds, 5, 13), BID_22_40, ruleShow(1), id("OpenClubBid2.oneClub_1D _3S")),

                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Clubs, 5, 13), BID_22_40, ruleShow(1), id("OpenClubBid2.oneClub_1D _3H")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Diamonds, 5, 13), BID_22_40, ruleShow(1), id("OpenClubBid2.oneClub_1D _3H")),

                shows(Bid._3D, shape(Suit.Diamonds, 6, 13), BID_18_22, ruleShow(1), id("OpenClubBid2.oneClub_1D _3D")),
                shows(Bid._3C, shape(Suit.Diamonds, 6, 13), BID_18_22, ruleShow(1), id("OpenClubBid2.oneClub_1D _3C")),

                shows(Bid._2NT, shape(Suit.Spades, 0, 4), shape(Suit.Hearts, 0, 4), BALANCED, BID_21_23, ruleShow(1), id("OpenClubBid2.oneClub_1D _2NT")),

                shows(Bid._2S, shape(Suit.Spades, 5, 13), BID_21_22, ruleShow(1), id("OpenClubBid2.oneClub_1D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 5, 13), BID_21_22, ruleShow(1), id("OpenClubBid2.oneClub_1D _2H")),

                shows(Bid._2D, BID_22_40, ruleShow(1), id("OpenClubBid2.oneClub_1D _2D")),

                shows(Bid._2C, shape(Suit.Clubs, 6, 13), shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), BID_12_17, ruleShow(1), id("OpenClubBid2.oneClub_1D _2C")),

                shows(Bid._1NT, shape(Suit.Spades, 0, 4), shape(Suit.Hearts, 0, 4), BALANCED, BID_18_20, ruleShow(1), id("OpenClubBid2.oneClub_1D _1NT")),

                shows(Bid._1H, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 5, 13), betterThan(Suit.Hearts, Suit.Spades), id("OpenClubBid2.oneClub_1D _1H")),
                shows(Bid._1H, shape(Suit.Hearts, 4, 13), shape(Suit.Spades, 4, 4), betterThan(Suit.Hearts, Suit.Spades), id("OpenClubBid2.oneClub_1D _1H")),

                shows(Bid._1S, shape(Suit.Spades, 4, 13), shape(Suit.Diamonds, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid2.oneClub_1D _1S")),
                shows(Bid._1H, shape(Suit.Hearts, 4, 13), shape(Suit.Diamonds, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid2.oneClub_1D _1H")),
                shows(Bid._1S, shape(Suit.Spades, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid2.oneClub_1D _1S")),
                shows(Bid._1H, shape(Suit.Hearts, 5, 13), BID_18_21, ruleShow(1), id("OpenClubBid2.oneClub_1D _1H")),
                shows(Bid._1S, shape(Suit.Spades, 4, 13), shape(Suit.Clubs, 5, 13), BID_12_21, ruleShow(1), id("OpenClubBid2.oneClub_1D _1S")),
                shows(Bid._1H, shape(Suit.Hearts, 4, 13), shape(Suit.Clubs, 5, 13), BID_12_21, ruleShow(1), id("OpenClubBid2.oneClub_1D _1H")),

                shows(Bid._1S, betterThan(Suit.Spades, Suit.Hearts), ruleShow(1), id("OpenClubBid2.oneClub_1D _1S")),
                shows(Bid._1H, betterThan(Suit.Hearts, Suit.Spades), ruleShow(1), id("OpenClubBid2.oneClub_1D _1H")),

                properties(new Call[]{Bid._2NT}, RespondClubBid3::oneClub_1D_2NT, false), //+
                properties(new Call[]{Bid._2D}, RespondClubBid3::oneClub_1D_2D, false), //+
                properties(new Call[]{Bid._1NT}, RespondClubBid3::oneClub_1D_1NT, false),//+
                properties(new Call[]{Bid._1S}, RespondClubBid3::oneClub_1D_1S, false),//+
                properties(new Call[]{Bid._1H}, RespondClubBid3::oneClub_1D_1H, false),//+
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }
}
