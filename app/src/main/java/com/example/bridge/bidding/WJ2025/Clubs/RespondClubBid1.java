package com.example.bridge.bidding.WJ2025.Clubs;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ.CompeteWJ;
import com.example.bridge.bidding.WJ.RecursionWJ;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondClubBid1 extends WJ2025 {
    public static final HandConstraint BID_0_6 = highCardPoints(0, 6);
    public static final HandConstraint BID_3_6 = highCardPoints(3, 6);
    public static final HandConstraint BID_7_9 = highCardPoints(7, 9);
    public static final HandConstraint BID_7_10 = highCardPoints(7, 10);
    public static final HandConstraint BID_7_11 = highCardPoints(7, 11);
    public static final HandConstraint BID_9_11 = highCardPoints(9, 11);
    public static final HandConstraint BID_11_12 = highCardPoints(11, 12);
    public static final HandConstraint BID_13_40 = highCardPoints(13, 40);
    public static final HandConstraint BID_7_40 = highCardPoints(7, 40);


    public static PositionCalls oneClub(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._2NT, shape(Suit.Hearts, 0, 3), shape(Suit.Spades, 0, 3), shape(Suit.Clubs, 0, 4), shape(Suit.Diamonds, 0, 4), BID_11_12, ruleShow(1), id("RespondClubBid1.oneClub _2NT")),
                shows(Bid._2S, shape(Suit.Hearts, 0, 3), shape(Suit.Spades, 0, 3), BID_13_40, ruleShow(1), id("RespondClubBid1.oneClub _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 8), shape(Suit.Spades, 5, 9), BID_7_9, ruleShow(1), id("RespondClubBid1.oneClub _2H")),

                //2C todo
                shows(Bid._1H, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 5, 13), betterThan(Suit.Hearts, Suit.Spades), BID_7_40, id("RespondClubBid1.oneClub _1H")),
                shows(Bid._1S, shape(Suit.Spades, 5, 13), BID_7_40, id("RespondClubBid1.oneClub _1H")),
                shows(Bid._1H, shape(Suit.Hearts, 5, 13), BID_7_40, id("RespondClubBid1.oneClub _1H")),

                shows(Bid._3S, shape(Suit.Spades, 7, 13), DECENT_PLUS_SUIT, BID_3_6, ruleShow(1), id("RespondClubBid1.oneClub _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 7, 13), DECENT_PLUS_SUIT, BID_3_6, ruleShow(1), id("RespondClubBid1.oneClub _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 6, 13), DECENT_PLUS_SUIT, BID_9_11, DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid1.oneClub _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 6, 13), DECENT_PLUS_SUIT, BID_9_11, DECENT_PLUS_SUIT, ruleShow(1), id("RespondClubBid1.oneClub _3C")),

                shows(Bid._1H, shape(Suit.Spades, 4, 13), shape(Suit.Hearts, 4, 13), betterThan(Suit.Hearts, Suit.Spades), BID_7_40, id("RespondClubBid1.oneClub _1H")),
                shows(Bid._1S, shape(Suit.Spades, 4, 13), BID_7_40, ruleShow(1), id("RespondClubBid1.oneClub _1S")),
                shows(Bid._1H, shape(Suit.Hearts, 4, 13), BID_7_40, ruleShow(1), id("RespondClubBid1.oneClub _1H")),

                shows(Bid._2D, shape(Suit.Diamonds, 5, 13), BID_13_40, ruleShow(1), id("RespondClubBid1.oneClub _2D")),
                shows(Bid._1NT, shape(Suit.Hearts, 0, 3), shape(Suit.Spades, 0, 3), shape(Suit.Clubs, 2, 4), shape(Suit.Diamonds, 2, 4), BID_7_10, ruleShow(1), id("RespondClubBid1.oneClub _1NT")),

                shows(Bid._1D, BID_0_6, ruleShow(1), id("RespondClubBid1.oneClub _1D")),
                shows(Bid._1D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), BID_7_11, ruleShow(1), id("RespondClubBid1.oneClub _1D")),
                shows(Bid._1D, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 0, 3), shape(Suit.Hearts, 0, 3), BID_7_11, ruleShow(1), id("RespondClubBid1.oneClub _1D")),

                properties(new Call[]{Bid._3S}, OpenClubBid2::oneClub_3S, false),
                properties(new Call[]{Bid._3H}, OpenClubBid2::oneClub_3H, false),
                properties(new Call[]{Bid._3D}, OpenClubBid2::oneClub_3D, false),
                properties(new Call[]{Bid._3C}, OpenClubBid2::oneClub_3C, false),
                properties(new Call[]{Bid._2NT}, OpenClubBid2::oneClub_2NT, false),
                properties(new Call[]{Bid._2S}, OpenClubBid2::oneClub_2S, false),
                properties(new Call[]{Bid._2H}, OpenClubBid2::oneClub_2H, false),
                properties(new Call[]{Bid._2D}, OpenClubBid2::oneClub_2D, false),
                properties(new Call[]{Bid._2C}, OpenClubBid2::oneClub_2C, false),
                properties(new Call[]{Bid._1NT}, OpenClubBid2::oneClub_1NT, false),
                properties(new Call[]{Bid._1S}, OpenClubBid2::oneClub_1S, false),
                properties(new Call[]{Bid._1H}, OpenClubBid2::oneClub_1H, false), // in progr
                properties(new Call[]{Bid._1D}, OpenClubBid2::oneClub_1D, false), //+
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


}
