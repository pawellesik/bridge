package com.example.bridge.bidding.WJ2025.Clubs;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondClubBid5 extends WJ2025 {

    public static final HandConstraint BID_4_6 = highCardPoints(4, 6);
    public static final HandConstraint BID_13_15 = highCardPoints(13, 15);
    public static final HandConstraint BID_10_11 = highCardPoints(10, 11);
    public static final HandConstraint BID_11_12 = highCardPoints(11, 12);
    public static final HandConstraint BID_10_12 = highCardPoints(10, 12);
    public static final HandConstraint BID_7_9 = highCardPoints(7, 9);
    public static final HandConstraint BID_14_17 = highCardPoints(14, 17);
    public static final HandConstraint BID_15_17 = highCardPoints(15, 17);
    public static final HandConstraint BID_12_14 = highCardPoints(12, 14);
    public static final HandConstraint BID_12_13 = highCardPoints(12, 13);


    public static PositionCalls oneClub_1D_2NT_3C_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3H")),
                shows(Bid._3S, shape(Suit.Spades, 6, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3H")),
                shows(Bid._3S, shape(Suit.Hearts, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3S")),
                shows(Bid._3S, shape(Suit.Hearts, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3S")),
                shows(Bid._3NT, BID_4_6, id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3NT")),
                shows(Call.PASS, shape(Suit.Diamonds, 6, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _PASS")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT_3C_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT_3C_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._2H, shape(Suit.Hearts, 6, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3C")),
                shows(Bid._2S, shape(Suit.Spades, 6, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _2H")),
                shows(Bid._2S, shape(Suit.Hearts, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _2S")),
                shows(Bid._2S, shape(Suit.Hearts, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _2S")),
                shows(Bid._3D, shape(Suit.Clubs, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), id("RespondClubBid5.oneClub_1D_1NT_2C_2D _3C")),
                shows(Bid._2NT, id("RespondClubBid5.oneClub_1D_1NT_2C_2D _2NT")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT_2C_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT_2C_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_3NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2C_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2C_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2C_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2C_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2C_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, shape5332(), BID_13_15, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _3NT")),
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), BID_10_11, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 4, 4), BID_10_11, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 4, 4), BID_10_11, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _3C")),
                shows(Bid._2NT, shape(Suit.Hearts, 5, 13), BALANCED, BID_11_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _2NT")),
                shows(Bid._2S, shape(Suit.Spades, 4, 4), BID_10_11, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 4), BID_10_12, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D _2H")),
                shows(Call.PASS, shape(Suit.Diamonds, 5, 13), BID_7_9, ruleShow(1), id("RespondClubBid5.oneClub_1H_1S_2C_2D pass")),
                //properties(new Call[]{Bid._3NT}, OpenClubBid6::oneClub_1H_1S_2C_2D_3NT, false),
                //properties(new Call[]{Bid._3H}, OpenClubBid6::oneClub_1H_1S_2C_2D_3H, false),
                //properties(new Call[]{Bid._3D}, OpenClubBid6::oneClub_1H_1S_2C_2D_3D, false),
                //properties(new Call[]{Bid._3C}, OpenClubBid6::oneClub_1H_1S_2C_2D_3C, false),
                //properties(new Call[]{Bid._2NT}, OpenClubBid6::oneClub_1H_1S_2C_2D_2NT, false),
                //properties(new Call[]{Bid._2S}, OpenClubBid6::oneClub_1H_1S_2C_2D_2S, false),
                //properties(new Call[]{Bid._2H}, OpenClubBid6::oneClub_1H_1S_2C_2D_2H, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2D_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2D_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2D_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2D_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2D_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_2D_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2D_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2D_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2D_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2D_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2C_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2C_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2C_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2C_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2C_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1NT_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 3, 3), BID_14_17, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _3H")),
                shows(Bid._3D, shape(Suit.Clubs, 5, 13), shape(Suit.Diamonds, 4, 13), BID_15_17, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), BID_12_14, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _3D")),
                shows(Bid._2NT, shape(Suit.Hearts, 0, 2), shape(Suit.Clubs, 0, 4), BID_12_14, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _2NT")),
                shows(Bid._2S, shape(Suit.Clubs, 6, 13), BID_15_17, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 3, 3), BID_12_13, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _2H")),

                //properties(new Call[]{Bid._3H}, OpenClubBid6::oneClub_1H_1NT_2C_2D_3H, false),
                //properties(new Call[]{Bid._3D}, OpenClubBid6::oneClub_1H_1NT_2C_2D_3D, false),
                //properties(new Call[]{Bid._3C}, OpenClubBid6::oneClub_1H_1NT_2C_2D_3C, false),
                //properties(new Call[]{Bid._2NT}, OpenClubBid6::oneClub_1H_1NT_2C_2D_2NT, false),
                //properties(new Call[]{Bid._2S}, OpenClubBid6::oneClub_1H_1NT_2C_2D_2S, false),
                //properties(new Call[]{Bid._2H}, OpenClubBid6::oneClub_1H_1NT_2C_2D_2H, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_1NT_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 3, 3), BID_14_17, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _3S")),
                shows(Bid._3D, shape(Suit.Clubs, 5, 13), shape(Suit.Diamonds, 4, 13), BID_15_17, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), BID_12_14, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _3D")),
                shows(Bid._2NT, shape(Suit.Spades, 0, 2), shape(Suit.Clubs, 0, 4), BID_12_14, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _2NT")),
                shows(Bid._2H, shape(Suit.Clubs, 6, 13), BID_15_17, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _2H")),
                shows(Bid._2S, shape(Suit.Spades, 3, 3), BID_12_13, ruleShow(1), id("RespondClubBid5.oneClub_1H_1NT_2C_2D _2S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2D_2H_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2D_2H_4C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2D_2H_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2D_2H_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2D_2H_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2D_2H_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2D_2H_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondClubBid5.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_2D_2H_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 6, 13), DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _4D")),
                shows(Bid._4C, shape(Suit.Clubs, 6, 13), DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _4C")),
                shows(Bid._3NT, BALANCED, ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _3NT")),
                shows(Bid._3S, shape(Suit.Spades, 4, 4), ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _3S")),
                shows(Bid._3H, shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _3D")),
                shows(Bid._3C, shape(Suit.Diamonds, 5, 13), ruleShow(1), id("RespondClubBid5.oneClub_1H_2D_2H_2NT _3C")),
                //properties(new Call[]{Bid._4D}, OpenClubBid6::oneClub_1H_2D_2H_2NT_4D, false),
                //properties(new Call[]{Bid._4C}, OpenClubBid6::oneClub_1H_2D_2H_2NT_4C, false),
                //properties(new Call[]{Bid._3NT}, OpenClubBid6::oneClub_1H_2D_2H_2NT_3NT, false),
                //properties(new Call[]{Bid._3S}, OpenClubBid6::oneClub_1H_2D_2H_2NT_3S, false),
                //properties(new Call[]{Bid._3H}, OpenClubBid6::oneClub_1H_2D_2H_2NT_3H, false),
                //properties(new Call[]{Bid._3D}, OpenClubBid6::oneClub_1H_2D_2H_2NT_3D, false),
                //properties(new Call[]{Bid._3C}, OpenClubBid6::oneClub_1H_2D_2H_2NT_3C, false),


                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S_2D_2H_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 6, 13), DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _4D")),
                shows(Bid._4C, shape(Suit.Clubs, 6, 13), DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _4C")),
                shows(Bid._3NT, BALANCED, ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _3NT")),
                shows(Bid._3H, shape(Suit.Hearts, 4, 4), ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _3H")),
                shows(Bid._3S, shape(Suit.Clubs, 4, 13), shape(Suit.Diamonds, 4, 13), ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _3S")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _3D")),
                shows(Bid._3C, shape(Suit.Diamonds, 5, 13), ruleShow(1), id("RespondClubBid5.oneClub_1S_2D_2H_2NT _3C")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
