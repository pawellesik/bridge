package com.example.bridge.bidding.WJ2025.Clubs;

import com.example.bridge.bidding.Conventions.BlackwoodWJ2025;
import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.TwoHears.RespondTwoHeartsBid2;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class OpenClubBid2 extends WJ2025 {

    public static final HandConstraint OPEN_BIDDING_22_40 = highCardPoints(18, 40);
    public static final HandConstraint OPEN_BIDDING_18_22 = highCardPoints(18, 22);
    public static final HandConstraint OPEN_BIDDING_21_23 = highCardPoints(21, 23);
    public static final HandConstraint OPEN_BIDDING_21_22 = highCardPoints(21, 22);
    public static final HandConstraint OPEN_BIDDING_11_17 = highCardPoints(11, 17);
    public static final HandConstraint OPEN_BIDDING_18_20 = highCardPoints(18, 20);
    public static final HandConstraint OPEN_BIDDING_18_21 = highCardPoints(18, 21);
    public static final HandConstraint OPEN_BIDDING_11_21 = highCardPoints(11, 21);


    public static PositionCalls oneClub_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4C, shape(Suit.Clubs, 5, 13), shape(Suit.Diamonds, 5, 13), OPEN_BIDDING_22_40, ruleShow(1), id("OpenClubBid2.oneClub_1D _4C")),
                shows(Bid._3S, shape(Suit.Spades, 5, 13), shape(Suit.Clubs, 5, 13), OPEN_BIDDING_22_40, ruleShow(1), id("OpenClubBid2.oneClub_1D _3S")),
                shows(Bid._3S, shape(Suit.Spades, 5, 13), shape(Suit.Diamonds, 5, 13), OPEN_BIDDING_22_40, ruleShow(1), id("OpenClubBid2.oneClub_1D _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Clubs, 5, 13), OPEN_BIDDING_22_40, ruleShow(1), id("OpenClubBid2.oneClub_1D _3H")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Diamonds, 5, 13), OPEN_BIDDING_22_40, ruleShow(1), id("OpenClubBid2.oneClub_1D _3H")),

                shows(Bid._3D, shape(Suit.Diamonds, 6, 13), OPEN_BIDDING_18_22, ruleShow(1), id("OpenClubBid2.oneClub_1D _3D")),
                shows(Bid._3C, shape(Suit.Diamonds, 6, 13), OPEN_BIDDING_18_22, ruleShow(1), id("OpenClubBid2.oneClub_1D _3C")),

                shows(Bid._2NT, shape(Suit.Spades, 0, 4), shape(Suit.Hearts, 0, 4), BALANCED, OPEN_BIDDING_21_23, ruleShow(1), id("OpenClubBid2.oneClub_1D _2NT")),

                shows(Bid._2S, shape(Suit.Spades, 5, 13), OPEN_BIDDING_21_22, ruleShow(1), id("OpenClubBid2.oneClub_1D _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 5, 13), OPEN_BIDDING_21_22, ruleShow(1), id("OpenClubBid2.oneClub_1D _2H")),

                shows(Bid._2D, OPEN_BIDDING_22_40, ruleShow(1), id("OpenClubBid2.oneClub_1D _2D")),

                shows(Bid._2C, shape(Suit.Clubs, 6, 13), shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), OPEN_BIDDING_11_17, ruleShow(1), id("OpenClubBid2.oneClub_1D _2C")),

                shows(Bid._1NT, shape(Suit.Spades, 0, 4), shape(Suit.Hearts, 0, 4), BALANCED, OPEN_BIDDING_18_20, ruleShow(1), id("OpenClubBid2.oneClub_1D _1NT")),

                shows(Bid._1S, shape(Suit.Spades, 4, 13), shape(Suit.Diamonds, 5, 13), OPEN_BIDDING_18_21, ruleShow(1), id("OpenClubBid2.oneClub_1D _1S")),
                shows(Bid._1H, shape(Suit.Hearts, 4, 13), shape(Suit.Diamonds, 5, 13), OPEN_BIDDING_18_21, ruleShow(1), id("OpenClubBid2.oneClub_1D _1H")),
                shows(Bid._1S, shape(Suit.Spades, 5, 13), OPEN_BIDDING_18_21, ruleShow(1), id("OpenClubBid2.oneClub_1D _1S")),
                shows(Bid._1H, shape(Suit.Hearts, 5, 13), OPEN_BIDDING_18_21, ruleShow(1), id("OpenClubBid2.oneClub_1D _1H")),
                shows(Bid._1S, shape(Suit.Spades, 4, 13), shape(Suit.Clubs, 5, 13), OPEN_BIDDING_11_21, ruleShow(1), id("OpenClubBid2.oneClub_1D _1S")),
                shows(Bid._1H, shape(Suit.Hearts, 4, 13), shape(Suit.Clubs, 5, 13), OPEN_BIDDING_11_21, ruleShow(1), id("OpenClubBid2.oneClub_1D _1H")),

                shows(Bid._1S, betterThan(Suit.Spades, Suit.Hearts), ruleShow(1), id("OpenClubBid2.oneClub_1D _1S")),
                shows(Bid._1H, betterThan(Suit.Spades, Suit.Hearts), ruleShow(1), id("OpenClubBid2.oneClub_1D _1H")),

                properties(new Call[]{Bid._4C}, RespondClubBid2::oneClub_1D_4C, false),
                properties(new Call[]{Bid._3S}, RespondClubBid2::oneClub_1D_3S, false),
                properties(new Call[]{Bid._3H}, RespondClubBid2::oneClub_1D_3H, false),
                properties(new Call[]{Bid._3D}, RespondClubBid2::oneClub_1D_3D, false),
                properties(new Call[]{Bid._3C}, RespondClubBid2::oneClub_1D_3C, false),
                properties(new Call[]{Bid._2NT}, RespondClubBid2::oneClub_1D_2NT, false),
                properties(new Call[]{Bid._2S}, RespondClubBid2::oneClub_1D_2S, false),
                properties(new Call[]{Bid._2H}, RespondClubBid2::oneClub_1D_2H, false),
                properties(new Call[]{Bid._2D}, RespondClubBid2::oneClub_1D_2D, false),
                properties(new Call[]{Bid._2C}, RespondClubBid2::oneClub_1D_2C, false),
                properties(new Call[]{Bid._1NT}, RespondClubBid2::oneClub_1D_1NT, false),
                properties(new Call[]{Bid._1S}, RespondClubBid2::oneClub_1D_1S, false),
                properties(new Call[]{Bid._1H}, RespondClubBid2::oneClub_1D_1H, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
