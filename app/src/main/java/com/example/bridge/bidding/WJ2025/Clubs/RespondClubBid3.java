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

public class RespondClubBid3 extends WJ2025 {
    public static final HandConstraint BID_5_6 = highCardPoints(5, 6);
    public static final HandConstraint BID_9_11 = highCardPoints(9, 11);
    public static final HandConstraint BID_7_9 = highCardPoints(7, 9);
    public static final HandConstraint BID_10_12 = highCardPoints(10, 12);
    public static final HandConstraint BID_8_11 = highCardPoints(8, 11);
    public static final HandConstraint BID_6_11 = highCardPoints(6, 11);
    public static final HandConstraint BID_4_6 = highCardPoints(4, 6);
    public static final HandConstraint BID_4_8 = highCardPoints(4, 8);
    public static final HandConstraint BID_13_40 = highCardPoints(13, 40);
    public static final HandConstraint BID_11_40 = highCardPoints(11, 40);
    public static final HandConstraint BID_7_10 = highCardPoints(7, 10);
    public static final HandConstraint BID_15_40 = highCardPoints(15, 40);
    public static final HandConstraint BID_10_22 = highCardPoints(10, 22);
    public static final HandConstraint BID_7_11 = highCardPoints(7, 11);
    public static final HandConstraint BID_10_40 = highCardPoints(10, 40);
    public static final HandConstraint BID_7_12 = highCardPoints(7, 12);

    public static PositionCalls xx(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4C, shape(Suit.Clubs, 5, 13), BID_8_11, ruleShow(1), id("RespondClubBid3.oneClub_1D_2NT _4C")),
                shows(Bid._4D, shape(Suit.Diamonds, 5, 13), BID_8_11, ruleShow(1), id("RespondClubBid3.oneClub_1D_2NT _4D")),

                shows(Bid._3S, shape(Suit.Diamonds, 5, 13), shape(Suit.Clubs, 4, 13), BID_6_11, ruleShow(1), id("RespondClubBid3.oneClub_1D_2NT _3C")),
                shows(Bid._3S, shape(Suit.Clubs, 5, 13), shape(Suit.Diamonds, 4, 13), BID_6_11, ruleShow(1), id("RespondClubBid3.oneClub_1D_2NT _3C")),


                shows(Bid._3H, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 0, 4), transferSuit(Suit.Spades), note("Spades transfer"), ruleShow(1), id("RespondClubBid3.oneClub_1D_2NT _3H")),
                shows(Bid._3D, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 0, 4), transferSuit(Suit.Hearts), note("Hearts transfer"), ruleShow(1), id("RespondClubBid3.oneClub_1D_2NT _3D")),

                shows(Bid._3C, shape(Suit.Spades, 4, 13), BID_4_6, note("Stayman"), ruleShow(1), id("RespondClubBid3.oneClub_1D_2NT _3D")),
                shows(Bid._3C, shape(Suit.Hearts, 4, 13), BID_4_6, note("Stayman"), ruleShow(1), id("RespondClubBid3.oneClub_1D_2NT _3D")),

                shows(Bid._3NT, BID_4_6, id("RespondClubBid3.oneClub_1D_2NT _3NT")),

                properties(new Call[]{Bid._3H}, OpenClubBid4::oneClub_1D_2NT_3H, false),
                properties(new Call[]{Bid._3D}, OpenClubBid4::oneClub_1D_2NT_3D, false),
                properties(new Call[]{Bid._3C}, OpenClubBid4::oneClub_1D_2NT_3C, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid3.oneClub_1D_2D _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid3.oneClub_1D_2D _3H")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid3.oneClub_1D_2D _3H")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid3.oneClub_1D_2D _3H")),
                shows(Bid._2NT, BALANCED, BID_5_6, ruleShow(1), id("RespondClubBid3.oneClub_1D_2D _3H")),
                shows(Bid._2H, note("Nothing interesting"), ruleShow(1), id("RespondClubBid3.oneClub_1D_2D _3H")),

                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, shape5431(Suit.Hearts), BID_4_6, ruleShow(1), id("RespondClubBid3.oneClub_1D_1NT _3H")),
                shows(Bid._3S, shape5431(Suit.Spades), BID_4_6, ruleShow(1), id("RespondClubBid3.oneClub_1D_1NT _3S")),

                shows(Bid._2H, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 0, 3), transferSuit(Suit.Spades), note("Spades transfer"), ruleShow(1), id("RespondClubBid3.oneClub_1D_1NT _2H")),
                shows(Bid._2D, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 0, 3), transferSuit(Suit.Hearts), note("Hearts transfer"), ruleShow(1), id("RespondClubBid3.oneClub_1D_1NT _2D")),

                shows(Bid._2C, shape(Suit.Spades, 4, 13), note("Stayman"), ruleShow(1), id("RespondClubBid3.oneClub_1D_1NT _2C")),
                shows(Bid._2C, shape(Suit.Hearts, 4, 13), note("Stayman"), ruleShow(1), id("RespondClubBid3.oneClub_1D_1NT _2C")),

                shows(Bid._3D, shape(Suit.Diamonds, 6, 13), BID_4_6, note("Invite"), ruleShow(1), id("RespondClubBid3.oneClub_1D_1NT _3D")),

                shows(Bid._3C, shape(Suit.Diamonds, 6, 13), transferSuit(Suit.Diamonds), note("Diamonds transfer"), ruleShow(1), id("RespondClubBid3.oneClub_1D_1NT _3C")),
                shows(Bid._2S, shape(Suit.Clubs, 6, 13), transferSuit(Suit.Clubs), note("Clubs transfer"), ruleShow(1), id("RespondClubBid3.oneClub_1D_1NT _2S")),

                properties(new Call[]{Bid._2H}, OpenClubBid4::oneClub_1D_1NT_2H, false),
                properties(new Call[]{Bid._2D}, OpenClubBid4::oneClub_1D_1NT_2D, false),
                properties(new Call[]{Bid._3C}, OpenClubBid4::oneClub_1D_1NT_3C, false),
                properties(new Call[]{Bid._2S}, OpenClubBid4::oneClub_1D_1NT_2S, false),
                properties(new Call[]{Bid._2C}, OpenClubBid4::oneClub_1D_1NT_2C, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3C, shape(Suit.Clubs, 6, 13), BID_9_11, ruleShow(1), id("RespondClubBid3.oneClub_1D_1S _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 6, 13), BID_9_11, ruleShow(1), id("RespondClubBid3.oneClub_1D_1S _3D")),

                shows(Bid._2S, shape(Suit.Spades, 4, 13), setTrumpColor(Suit.Spades), BID_4_6, ruleShow(1), id("RespondClubBid3.oneClub_1D_1S _2S")),

                shows(Bid._2H, shape(Suit.Diamonds, 5, 13), shape(Suit.Clubs, 4, 13), BID_9_11, ruleShow(1), id("RespondClubBid3.oneClub_1D_1S _2H")),
                shows(Bid._2H, shape(Suit.Clubs, 5, 13), shape(Suit.Diamonds, 4, 13), BID_9_11, ruleShow(1), id("RespondClubBid3.oneClub_1D_1S _2H")),

                shows(Bid._2C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 0, 3), BID_4_8, ruleShow(1), id("RespondClubBid3.oneClub_1D_1S _2C")),
                shows(Bid._2D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 0, 3), BID_4_8, ruleShow(1), id("RespondClubBid3.oneClub_1D_1S _2D")),

                shows(Bid._1NT, shape(Suit.Spades, 0, 3), BID_4_6, ruleShow(1), id("RespondClubBid3.oneClub_1D_1S _1NT")),

                properties(new Call[]{Bid._1NT}, OpenClubBid4::oneClub_1D_1S_1NT, false),//+
                properties(new Call[]{Bid._2C}, OpenClubBid4::oneClub_1D_1S_2C, false), //+
                properties(new Call[]{Bid._2D}, OpenClubBid4::oneClub_1D_1S_2D, false), //+

                properties(new Call[]{Bid._2H}, OpenClubBid4::oneClub_1D_1S_2H, false), //+
                properties(new Call[]{Bid._3C}, OpenClubBid4::oneClub_1D_1S_3C, false),//+
                properties(new Call[]{Bid._3D}, OpenClubBid4::oneClub_1D_1S_3D, false),//+
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3C, shape(Suit.Clubs, 6, 13), BID_9_11, ruleShow(1), id("RespondClubBid3.oneClub_1D_1H _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 6, 13), BID_9_11, ruleShow(1), id("RespondClubBid3.oneClub_1D_1H _3D")),

                shows(Bid._2S, shape(Suit.Diamonds, 5, 13), shape(Suit.Clubs, 4, 13), BID_9_11, ruleShow(1), id("RespondClubBid3.oneClub_1D_1H _2S")),
                shows(Bid._2S, shape(Suit.Clubs, 5, 13), shape(Suit.Diamonds, 4, 13), BID_9_11, ruleShow(1), id("RespondClubBid3.oneClub_1D_1H _2S")),

                shows(Bid._2H, shape(Suit.Hearts, 4, 13), BID_4_6, ruleShow(1), id("RespondClubBid3.oneClub_1D_1H _2H")),

                shows(Bid._2C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 0, 3), BID_4_8, ruleShow(1), id("RespondClubBid3.oneClub_1D_1H _2C")),
                shows(Bid._2D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 0, 3), BID_4_8, ruleShow(1), id("RespondClubBid3.oneClub_1D_1H _2D")),

                shows(Bid._1NT, shape(Suit.Spades, 0, 3), BID_4_6, ruleShow(1), id("RespondClubBid3.oneClub_1D_1H _2D")),
                shows(Bid._1S, shape(Suit.Spades, 4, 13), shape(Suit.Hearts, 0, 3), BID_4_6, ruleShow(1), id("RespondClubBid3.oneClub_1D_1H _2D")),

                properties(new Call[]{Bid._1NT}, OpenClubBid4::oneClub_1D_1H_1NT, false), //+
                properties(new Call[]{Bid._2C}, OpenClubBid4::oneClub_1D_1H_2C, false), //+
                properties(new Call[]{Bid._2D}, OpenClubBid4::oneClub_1D_1H_2D, false), //+

                properties(new Call[]{Bid._2S}, OpenClubBid4::oneClub_1D_1H_2S, false),// +
                properties(new Call[]{Bid._3C}, OpenClubBid4::oneClub_1D_1H_3C, false),// +
                properties(new Call[]{Bid._3D}, OpenClubBid4::oneClub_1D_1H_3D, false), // +
                //properties(new Call[]{Bid._1S}, OpenClubBid4::oneClub_1D_1H_1S, false), nie widzę potrzeby
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 1, 2), stopped(Suit.Diamonds), BID_13_40, note("Cue bid"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4D")),
                shows(Bid._4D, shape(Suit.Diamonds, 0, 0), BID_13_40, note("Cue bid"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4D")),

                shows(Bid._4C, shape(Suit.Clubs, 1, 2), stopped(Suit.Clubs), BID_13_40, note("Cue bid"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4C")),
                shows(Bid._4C, shape(Suit.Clubs, 0, 0), BID_13_40, note("Cue bid"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4C")),

                shows(Bid._3NT, shape(Suit.Spades, 1, 2), stopped(Suit.Spades), BID_13_40, note("Cue bid"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _3NT")),
                shows(Bid._3NT, shape(Suit.Spades, 0, 0), BID_13_40, note("Cue bid"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _3NT")),

                shows(Bid._3S, BID_13_40, note("Asking for shortness"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _3S")),

                properties(new Call[]{Bid._3S}, OpenClubBid4::oneClub_1H_3H_3S, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 1, 2), stopped(Suit.Diamonds), BID_13_40, note("Cue bid"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4D")),
                shows(Bid._4D, shape(Suit.Diamonds, 0, 0), BID_13_40, note("Cue bid"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4D")),

                shows(Bid._4C, shape(Suit.Clubs, 1, 2), stopped(Suit.Clubs), BID_13_40, note("Cue bid"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4C")),
                shows(Bid._4C, shape(Suit.Clubs, 0, 0), BID_13_40, note("Cue bid"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4C")),

                shows(Bid._4H, shape(Suit.Hearts, 1, 2), stopped(Suit.Hearts), BID_13_40, note("Cue bid"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4H")),
                shows(Bid._4H, shape(Suit.Hearts, 0, 0), BID_13_40, note("Cue bid"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4H")),

                shows(Bid._3NT, BID_13_40, note("Asking for shortness"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _3NT")),

                properties(new Call[]{Bid._3NT}, OpenClubBid4::oneClub_1S_3S_3NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


    public static PositionCalls oneClub_1H_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                // shows(Bid._4NT, BALANCED, BID_12_22, ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4NT")),
                shows(Bid._4S, shape(Suit.Spades, 0, 1), shape(Suit.Hearts, 6, 13), BID_10_22, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4S")),
                shows(Bid._4D, shape(Suit.Diamonds, 0, 1), shape(Suit.Hearts, 6, 13), BID_10_22, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4D")),
                shows(Bid._4C, shape(Suit.Clubs, 0, 1), shape(Suit.Hearts, 6, 13), BID_10_22, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4C")),
                shows(Bid._3NT, BALANCED, BID_7_11, ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4C")),
                shows(Bid._3S, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 4, 13), BID_10_22, ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 4, 13), BID_10_22, ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 4, 13), BID_10_22, ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _3C")),
                properties(new Call[]{Bid._3NT}, OpenClubBid4::oneClub_1H_2NT_3NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4H, shape(Suit.Hearts, 0, 1), shape(Suit.Spades, 6, 13), BID_10_22, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4H")),
                shows(Bid._4D, shape(Suit.Diamonds, 0, 1), shape(Suit.Spades, 6, 13), BID_10_22, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4D")),
                shows(Bid._4C, shape(Suit.Clubs, 0, 1), shape(Suit.Spades, 6, 13), BID_10_22, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4C")),

                shows(Bid._3NT, BALANCED, BID_7_11, ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _4C")),

                shows(Bid._3S, shape(Suit.Spades, 6, 13), ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _3H")),

                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 4, 13), BID_10_22, ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _3S")),

                shows(Bid._3D, shape(Suit.Diamonds, 4, 13), BID_10_22, ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 4, 13), BID_10_22, ruleShow(1), id("RespondClubBid3.oneClub_1H_2NT _3C")),
                properties(new Call[]{Bid._3NT}, OpenClubBid4::oneClub_1S_2NT_3NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 0, 1), BID_15_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _4D")),
                shows(Bid._4C, shape(Suit.Clubs, 0, 1), BID_15_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _4D")),
                shows(Bid._3S, shape(Suit.Spades, 0, 1), BID_15_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _3S")),
                shows(Bid._3NT, shape4333(Suit.Hearts), ruleShow(1), BID_11_40, id("RespondClubBid3.oneClub_1H_2H _3NT")),
                shows(Bid._3H, BID_10_12, note("Invite"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _3H")),
                shows(Bid._2NT, BALANCED, BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _2NT")),

                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _3D")),
                shows(Bid._3C, shape(Suit.Diamonds, 5, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _3C")),
                shows(Bid._2S, shape(Suit.Spades, 4, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _2S")),

                shows(Call.PASS, BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _pass")),
                properties(new Call[]{Bid._2NT}, OpenClubBid4::oneClub_1H_2H_2NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 0, 1), BID_15_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _4D")),
                shows(Bid._4C, shape(Suit.Clubs, 0, 1), BID_15_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _4D")),
                shows(Bid._4H, shape(Suit.Hearts, 0, 1), BID_15_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _4H")),

                shows(Bid._3NT, shape4333(Suit.Spades), ruleShow(1), BID_11_40, id("RespondClubBid3.oneClub_1H_2H _3NT")),
                shows(Bid._3S, BID_10_12, note("Invite"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _3S")),
                shows(Bid._2NT, BALANCED, BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _2NT")),

                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _3D")),
                shows(Bid._3C, shape(Suit.Diamonds, 5, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _3C")),
                shows(Call.PASS, BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _pass")),

                properties(new Call[]{Bid._2NT}, OpenClubBid4::oneClub_1S_2S_2NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4D, shape(Suit.Hearts, 4, 13), shape(Suit.Diamonds, 0, 1), setTrumpColor(Suit.Hearts), BID_15_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1S_2H _4D")),
                shows(Bid._4C, shape(Suit.Hearts, 4, 13), shape(Suit.Clubs, 0, 1), setTrumpColor(Suit.Hearts), BID_15_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1S_2H _4C")),
                shows(Bid._3S, shape(Suit.Hearts, 4, 13), shape(Suit.Spades, 0, 1), setTrumpColor(Suit.Hearts), BID_15_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2H _3S")),

                shows(Bid._3NT, shape4333(Suit.Hearts), ruleShow(1), BID_11_40, id("RespondClubBid3.oneClub_1S_2H _3NT")),
                shows(Bid._3H, shape(Suit.Hearts, 4, 13), setTrumpColor(Suit.Hearts), BID_10_12, note("Invite"), ruleShow(1), id("RespondClubBid3.oneClub_1S_2H _3S")),
                shows(Bid._2NT, BALANCED, shape(Suit.Hearts, 2, 3), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1S_2H _2NT")),

                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 0, 3), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1S_2H _3D")),
                shows(Bid._3C, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 0, 3), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1S_2H _3C")),
                shows(Call.PASS, BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1S_2H _pass")),

                //properties(new Call[]{Bid._2NT}, OpenClubBid4::oneClub_1S_2H_2NT, false), //todo ?
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3NT, shape(Suit.Hearts, 7, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _3NT")),
                shows(Bid._3S, shape(Suit.Hearts, 7, 13), BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _3H")),
                shows(Bid._3D, shape(Suit.Hearts, 6, 13), BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _3D")),
                shows(Bid._3C, shape(Suit.Hearts, 5, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _3C")),
                shows(Bid._2NT, shape(Suit.Hearts, 5, 13), BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _2NT")),
                shows(Bid._2S, shape(Suit.Hearts, 4, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 13), BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _2H")),
                properties(new Call[]{Bid._2H}, OpenClubBid4::oneClub_1H_2D_2H, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3NT, shape(Suit.Spades, 7, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _3NT")),
                shows(Bid._3S, shape(Suit.Spades, 7, 13), BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _3S")),
                shows(Bid._3H, shape(Suit.Spades, 6, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _3H")),
                shows(Bid._3D, shape(Suit.Spades, 6, 13), BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _3D")),
                shows(Bid._3C, shape(Suit.Spades, 5, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _3C")),
                shows(Bid._2NT, shape(Suit.Spades, 5, 13), BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _2NT")),
                shows(Bid._2S, shape(Suit.Spades, 4, 13), BID_11_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _2S")),
                shows(Bid._2H, shape(Suit.Spades, 4, 13), BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2D _2H")),
                properties(new Call[]{Bid._2H}, OpenClubBid4::oneClub_1S_2D_2H, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), DECENT_PLUS_SUIT, BID_9_11, ruleShow(1), id("RespondClubBid3.oneClub_1H_2C _3H")),
                shows(Bid._2H, shape(Suit.Hearts, 7, 13), BID_7_10, id("RespondClubBid3.oneClub_1H_2C _2H")),
                shows(Bid._2H, shape(Suit.Hearts, 6, 13), DECENT_PLUS_SUIT, BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2C _2H")),
                shows(Bid._3C, shape(Suit.Clubs, 3, 13), setTrumpColor(Suit.Clubs), BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2C _3C")),
                shows(Bid._2NT, BALANCED, BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1H_2C _3C")),
                shows(Bid._2S, shape(Suit.Spades, 4, 13), BID_13_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_2C _2S")),
                shows(Bid._2D, BID_11_40, shape(Suit.Spades, 0, 3), note("Artificial, forcing for one round"), ruleShow(1), id("RespondClubBid3.oneClub_1H_2C _2D")),
                properties(new Call[]{Bid._2D}, OpenClubBid4::oneClub_1H_2C_2D, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 6, 13), DECENT_PLUS_SUIT, BID_9_11, ruleShow(1), id("RespondClubBid3.oneClub_1S_2C _3S")),
                shows(Bid._2S, shape(Suit.Spades, 7, 13), BID_7_10, id("RespondClubBid3.oneClub_1S_2C _2S")),
                shows(Bid._2S, shape(Suit.Spades, 6, 13), DECENT_PLUS_SUIT, BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1S_2C _2S")),
                shows(Bid._3C, shape(Suit.Clubs, 3, 13), setTrumpColor(Suit.Clubs), BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1S_2C _3C")),
                shows(Bid._2NT, BALANCED, BID_7_10, ruleShow(1), id("RespondClubBid3.oneClub_1S_2C _3C")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 13), shape(Suit.Spades, 5, 13), BID_10_40, ruleShow(1), id("RespondClubBid3.oneClub_1S_2C _2H")),
                shows(Bid._2D, BID_11_40, shape(Suit.Hearts, 0, 3), note("Artificial, forcing for one round"), ruleShow(1), id("RespondClubBid3.oneClub_1S_2C _2D")),
                properties(new Call[]{Bid._2D}, OpenClubBid4::oneClub_1S_2C_2D, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4C, shape(Suit.Hearts, 6, 13), shape(Suit.Clubs, 0, 1), setTrumpColor(Suit.Hearts), BID_13_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _4C")),
                shows(Bid._4D, shape(Suit.Hearts, 6, 13), shape(Suit.Diamonds, 0, 1), setTrumpColor(Suit.Hearts), BID_13_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _4D")),
                shows(Bid._3S, shape(Suit.Hearts, 6, 13), shape(Suit.Spades, 0, 1), BID_13_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), DECENT_PLUS_SUIT, BID_10_12, ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _3H")),

                shows(Bid._3D, shape(Suit.Hearts, 5, 13), shape(Suit.Clubs, 5, 13), BID_13_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _3D")),
                shows(Bid._3D, shape(Suit.Hearts, 5, 13), shape(Suit.Diamonds, 5, 13), BID_13_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _3D")),
                shows(Bid._3D, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 5, 13), BID_13_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _3D")),

                shows(Bid._3C, shape(Suit.Clubs, 4, 13), BID_7_9, note("Sign off"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _3C")),
                shows(Bid._2S, shape(Suit.Spades, 4, 13), BID_13_40, ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 6, 13), BID_7_9, note("Sign off"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _2H")),

                shows(Bid._2D, BID_13_40, ruleDescription("Strong checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _2D")),
                shows(Bid._2C, BID_10_12, shape(Suit.Hearts, 5, 13), ruleDescription("Weak checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _2D")),
                shows(Bid._2C, BID_10_12, shape(Suit.Spades, 5, 13), ruleDescription("Weak checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _2D")),
                shows(Bid._2C, BID_10_12, shape(Suit.Clubs, 5, 13), ruleDescription("Weak checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _2D")),
                shows(Bid._2C, BID_10_12, shape(Suit.Diamonds, 5, 13), ruleDescription("Weak checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1NT _2D")),

                properties(new Call[]{Bid._3C}, OpenClubBid4::oneClub_1H_1NT_3C, false), //+
                properties(new Call[]{Bid._2H}, OpenClubBid4::oneClub_1H_1NT_2H, false), //+
                properties(new Call[]{Bid._2D}, OpenClubBid4::oneClub_1H_1NT_2D, false), //+
                properties(new Call[]{Bid._2C}, OpenClubBid4::oneClub_1H_1NT_2C, false), //+
                properties(new Call[]{Bid._4C, Bid._4D, Bid._3S}, OpenClubBid4::oneClub_1H_1NT_4C4D3S, false), //+
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_1NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4C, shape(Suit.Spades, 6, 13), shape(Suit.Clubs, 0, 1), setTrumpColor(Suit.Spades), BID_13_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _4C")),
                shows(Bid._4D, shape(Suit.Spades, 6, 13), shape(Suit.Diamonds, 0, 1), setTrumpColor(Suit.Spades), BID_13_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _4D")),
                shows(Bid._4H, shape(Suit.Spades, 6, 13), shape(Suit.Hearts, 0, 1), BID_13_40, note("Splinter"), ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _4H")),

                shows(Bid._3S, shape(Suit.Spades, 6, 13), DECENT_PLUS_SUIT, BID_10_12, ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _3S")),

                shows(Bid._3D, shape(Suit.Spades, 5, 13), shape(Suit.Clubs, 5, 13), BID_13_40, ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _3D")),
                shows(Bid._3D, shape(Suit.Spades, 5, 13), shape(Suit.Diamonds, 5, 13), BID_13_40, ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _3D")),
                shows(Bid._3D, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 5, 13), BID_13_40, ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _3D")),

                shows(Bid._3C, shape(Suit.Clubs, 4, 13), BID_7_9, note("Sign off"), ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _3C")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 13), BID_13_40, ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _2H")),
                shows(Bid._2S, shape(Suit.Spades, 6, 13), BID_7_9, note("Sign off"), ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _2S")),

                shows(Bid._2D, BID_13_40, ruleDescription("Strong checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _2D")),
                shows(Bid._2C, BID_10_12, shape(Suit.Hearts, 5, 13), ruleDescription("Weak checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _2D")),
                shows(Bid._2C, BID_10_12, shape(Suit.Spades, 5, 13), ruleDescription("Weak checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _2D")),
                shows(Bid._2C, BID_10_12, shape(Suit.Clubs, 5, 13), ruleDescription("Weak checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _2D")),
                shows(Bid._2C, BID_10_12, shape(Suit.Diamonds, 5, 13), ruleDescription("Weak checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1S_1NT _2D")),

                properties(new Call[]{Bid._3C}, OpenClubBid4::oneClub_1S_1NT_3C, false),
                properties(new Call[]{Bid._2S}, OpenClubBid4::oneClub_1S_1NT_2S, false),
                properties(new Call[]{Bid._2D}, OpenClubBid4::oneClub_1S_1NT_2D, false),
                properties(new Call[]{Bid._2C}, OpenClubBid4::oneClub_1S_1NT_2C, false),
                properties(new Call[]{Bid._4C, Bid._4D, Bid._4H}, OpenClubBid4::oneClub_1S_1NT_4C4D4H, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3C, shape(Suit.Clubs, 6, 13), BID_7_9, ruleShow(1), id("RespondClubBid3.oneClub_1H_1S _3C")), //+

                shows(Bid._2D, shape(Suit.Spades, 4, 13), BID_13_40, ruleDescription("Strong checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1S _2D")),
                shows(Bid._2D, shape(Suit.Hearts, 5, 13), BID_13_40, ruleDescription("Strong checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1S _2D")),

                shows(Bid._2C, shape(Suit.Spades, 4, 13), BID_10_12, ruleDescription("Weak checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1S _2C")),
                shows(Bid._2C, shape(Suit.Hearts, 5, 13), BID_10_12, ruleDescription("Weak checkback"), ruleShow(1), id("RespondClubBid3.oneClub_1H_1S _2C")),

                shows(Bid._2S, shape(Suit.Spades, 4, 13), setTrumpColor(Suit.Spades), BID_7_9, id("RespondClubBid3.oneClub_1H_1S _2S")),
                shows(Bid._1NT, shape(Suit.Spades, 0, 3), ruleShow(1), id("RespondClubBid3.oneClub_1H_1S _1NT")),

                properties(new Call[]{Bid._2D}, OpenClubBid4::oneClub_1H_1S_2D, true),//+
                properties(new Call[]{Bid._2C}, OpenClubBid4::oneClub_1H_1S_2C, true),//+
                properties(new Call[]{Bid._1NT}, OpenClubBid4::oneClub_1H_1S_1NT, true),//+
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._2S, shape(Suit.Spades, 4, 13), betterThan(Suit.Spades, Suit.Hearts), ruleShow(1), id("RespondClubBid3.oneClub_2C_2D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 13), betterThan(Suit.Hearts, Suit.Spades), ruleShow(1), id("RespondClubBid3.oneClub_2C_2D _2H")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_2H_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3NT, shape5422(), ruleShow(1), id("RespondClubBid3.oneClub_2H_2NT _3NT")),
                shows(Bid._3S, shape(Suit.Spades, 6, 13), ruleShow(1), id("RespondClubBid3.oneClub_2H_2NT _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), ruleShow(1), id("RespondClubBid3.oneClub_2H_2NT _3H")),
                shows(Bid._3D, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 4, 13), shape(Suit.Diamonds, 3, 13), ruleShow(1), id("RespondClubBid3.oneClub_2H_2NT _3D")),
                shows(Bid._3C, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 4, 13), shape(Suit.Clubs, 3, 13), ruleShow(1), id("RespondClubBid3.oneClub_2H_2NT _3C")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_3D_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4H, shape(Suit.Hearts, 3, 13), ruleShow(1), id("RespondClubBid3.oneClub_3D_3H _4H")),
                shows(Bid._4D, shape(Suit.Diamonds, 7, 13), ruleShow(1), id("RespondClubBid3.oneClub_3D_3H _4D")),
                shows(Bid._3NT, BALANCED, ruleShow(1), id("RespondClubBid3.oneClub_3D_3H _3NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_3C_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4H, shape(Suit.Hearts, 3, 13), ruleShow(1), id("RespondClubBid3.oneClub_3C_3H _4H")),
                shows(Bid._4C, shape(Suit.Clubs, 7, 13), ruleShow(1), id("RespondClubBid3.oneClub_3C_3H _4D")),
                shows(Bid._3NT, BALANCED, ruleShow(1), id("RespondClubBid3.oneClub_3C_3H _3NT")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    //-----------------------------------------------------------------------------------------------------------------
    //----------------------------------------------- bez rules -------------------------------------------------------
    //-----------------------------------------------------------------------------------------------------------------

    public static PositionCalls oneClub_1H_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(Blackwood102.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 2, 13), id("RespondClubBid3.oneClub_1H_2S _3S")),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }
}
