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

public class RespondClubBid4 extends WJ2025 {

    public static final HandConstraint BIDDING_4_6 = highCardPoints(4, 6);

    public static PositionCalls oneClub_1D_2NT_3C_3D(PositionState ps) {//todo ?
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _3H")),
                shows(Bid._3S, shape(Suit.Spades, 6, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _3H")),
                shows(Bid._3S, shape(Suit.Hearts, 5, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _3S")),
                shows(Bid._3S, shape(Suit.Hearts, 5, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _3S")),
                shows(Bid._3NT, BIDDING_4_6, id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _3NT")),
                shows(Call.PASS, shape(Suit.Diamonds, 6, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _PASS")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT_3C_3H(PositionState ps) {//todo ?
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT_3C_3S(PositionState ps) {//todo ?
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT_2C_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._2H, shape(Suit.Hearts, 6, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _3C")),
                shows(Bid._2S, shape(Suit.Spades, 6, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 5, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _2H")),
                shows(Bid._2S, shape(Suit.Hearts, 5, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _2S")),
                shows(Bid._2S, shape(Suit.Hearts, 5, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _2S")),
                shows(Bid._3D, shape(Suit.Clubs, 5, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _3C")),
                shows(Bid._2NT, id("RespondTwoHeartsBid1.oneClub_1D_1NT_2C_2D _2NT")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT_2C_2H(PositionState ps) {//todo ?
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1NT_2C_2S(PositionState ps) {//todo ?
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_3NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H_1S_1NT_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

}
