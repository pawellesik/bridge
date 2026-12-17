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

public class RespondClubBid2 extends WJ2025 {

    public static final HandConstraint OPEN_BIDDING_9_11 = highCardPoints(9, 11);
    public static final HandConstraint OPEN_BIDDING_4_6 = highCardPoints(4, 6);
    public static final HandConstraint OPEN_BIDDING_4_8 = highCardPoints(4, 8);

    public static PositionCalls oneClub_1D_4C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3C, shape(Suit.Clubs, 6, 13), OPEN_BIDDING_9_11, ruleShow(1), id("RespondClubBid2.oneClub_1D_1S _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 6, 13), OPEN_BIDDING_9_11, ruleShow(1), id("RespondClubBid2.oneClub_1D_1S _3D")),

                shows(Bid._2S, shape(Suit.Spades, 4, 13), OPEN_BIDDING_4_6, ruleShow(1), id("RespondClubBid2.oneClub_1D_1S _2S")),

                shows(Bid._2H, shape(Suit.Hearts, 5, 13), shape(Suit.Clubs, 4, 13), OPEN_BIDDING_9_11, ruleShow(1), id("RespondClubBid2.oneClub_1D_1S _2H")),
                shows(Bid._2H, shape(Suit.Spades, 5, 13), shape(Suit.Diamonds, 4, 13), OPEN_BIDDING_9_11, ruleShow(1), id("RespondClubBid2.oneClub_1D_1S _2H")),

                shows(Bid._2C, shape(Suit.Clubs, 5, 13), OPEN_BIDDING_4_8, ruleShow(1), id("RespondClubBid2.oneClub_1D_1S _2C")),
                shows(Bid._2D, shape(Suit.Diamonds, 5, 13), OPEN_BIDDING_4_8, ruleShow(1), id("RespondClubBid2.oneClub_1D_1S _2D")),

                shows(Bid._1NT, shape(Suit.Hearts, 0, 3), OPEN_BIDDING_4_6, ruleShow(1), id("RespondClubBid2.oneClub_1D_1S _2D")),

                properties(new Call[]{Bid._1NT}, OpenClubBid3::oneClub_1D_1S_1NT, false),
                properties(new Call[]{Bid._2C}, OpenClubBid3::oneClub_1D_1S_2C, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3C, shape(Suit.Clubs, 6, 13), OPEN_BIDDING_9_11, ruleShow(1), id("RespondClubBid2.oneClub_1D_1H _3C")),
                shows(Bid._3D, shape(Suit.Diamonds, 6, 13), OPEN_BIDDING_9_11, ruleShow(1), id("RespondClubBid2.oneClub_1D_1H _3D")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), shape(Suit.Clubs, 4, 13), OPEN_BIDDING_9_11, ruleShow(1), id("RespondClubBid2.oneClub_1D_1H _2S")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), shape(Suit.Diamonds, 4, 13), OPEN_BIDDING_9_11, ruleShow(1), id("RespondClubBid2.oneClub_1D_1H _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 13), OPEN_BIDDING_4_6, ruleShow(1), id("RespondClubBid2.oneClub_1D_1H _2H")),

                shows(Bid._2C, shape(Suit.Clubs, 5, 13), OPEN_BIDDING_4_8, ruleShow(1), id("RespondClubBid2.oneClub_1D_1H _2C")),
                shows(Bid._2D, shape(Suit.Diamonds, 5, 13), OPEN_BIDDING_4_8, ruleShow(1), id("RespondClubBid2.oneClub_1D_1H _2D")),

                shows(Bid._1NT, shape(Suit.Spades, 0, 3), OPEN_BIDDING_4_6, ruleShow(1), id("RespondClubBid2.oneClub_1D_1H _2D")),
                shows(Bid._1S, shape(Suit.Spades, 4, 13), OPEN_BIDDING_4_6, ruleShow(1), id("RespondClubBid2.oneClub_1D_1H _2D")),

                properties(new Call[]{Bid._1NT}, OpenClubBid3::oneClub_1D_1H_1NT, false),
                properties(new Call[]{Bid._2C}, OpenClubBid3::oneClub_1D_1H_2C, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
