package com.example.bridge.bidding.WJBasic.Heart;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ.CompeteWJ;
import com.example.bridge.bidding.WJ.RecursionWJ;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondHeartBid1 extends WJ2025 {

    public static final HandConstraint BID_12_14 = highCardPoints(12, 14);
    public static final HandConstraint BID_10_11 = highCardPoints(10, 11);
    public static final HandConstraint BID_7_9 = highCardPoints(7, 9);
    public static final HandConstraint BID_12_40 = highCardPoints(12, 40);
    public static final HandConstraint BID_7_10 = highCardPoints(7, 10);
    public static final HandConstraint BID_7_40 = highCardPoints(7, 40);
    public static final HandConstraint BID_4_6 = highCardPoints(4, 6);
    public static final HandConstraint BID_13_15 = highCardPoints(13, 15);


    public static PositionCalls oneHeart(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);


        choices.addRules(
                shows(Bid._4H, shape(Suit.Hearts, 5, 13), setTrumpColor(Suit.Hearts), BID_4_6, note("Block"), ruleShow(1), id("RespondHeartBid1.oneHeart _4H")),

                shows(Bid._3S, shape(Suit.Hearts, 4, 13), shape(Suit.Spades, 0, 1), setTrumpColor(Suit.Hearts), BID_12_40, ruleShow(1), note("Splinter"), id("RespondHeartBid1.oneHeart _3S")),
                shows(Bid._4C, shape(Suit.Hearts, 4, 13), shape(Suit.Clubs, 0, 1), setTrumpColor(Suit.Hearts), BID_12_40, ruleShow(1), note("Splinter"), id("RespondHeartBid1.oneHeart _4C")),
                shows(Bid._4D, shape(Suit.Hearts, 4, 13), shape(Suit.Diamonds, 0, 1), setTrumpColor(Suit.Hearts), BID_12_40, ruleShow(1), note("Splinter"), id("RespondHeartBid1.oneHeart _4D")),

                shows(Bid._3NT, shape(Suit.Hearts, 0, 2), shape(Suit.Spades, 0, 3), PAIR_BALANCED, BID_13_15, ruleShow(1), id("RespondHeartBid1.oneHeart _2NT")),

                shows(Bid._2NT, shape(Suit.Hearts, 3, 13), setTrumpColor(Suit.Hearts), BID_10_11, note("Invite"), ruleShow(1), id("RespondHeartBid1.oneHeart _2NT")),

                shows(Bid._3D, shape(6, 13), shape(Suit.Hearts, 0, 2), BID_10_11, ruleShow(1), id("RespondHeartBid1.oneHeart _3D")),
                shows(Bid._3C, shape(6, 13), shape(Suit.Hearts, 0, 2), BID_10_11, ruleShow(1), id("RespondHeartBid1.oneHeart _3C")),

                shows(Bid._2H, shape(Suit.Hearts, 3, 13), BID_7_9, ruleShow(1), id("RespondHeartBid1.oneHeart _2H")),

                shows(Bid._2S, shape(5, 13), shape(Suit.Hearts, 0, 2), BID_12_40, ruleShow(1), id("RespondHeartBid1.oneHeart _2S")),

                shows(Bid._2C, shape(5, 13), shape(Suit.Hearts, 0, 2), BID_12_40, ruleShow(1), id("RespondHeartBid1.oneHeart _2C")),
                shows(Bid._2C, shape(Suit.Hearts, 3, 13), setTrumpColor(Suit.Hearts), BID_12_40, note("forcing"), ruleShow(1), id("RespondHeartBid1.oneHeart _2C")),

                shows(Bid._1S, shape(5, 13), shape(Suit.Hearts, 0, 2), BID_7_40, id("RespondHeartBid1.oneHeart _1S")),

                shows(Bid._2D, shape(5, 13), shape(Suit.Hearts, 0, 2), BID_12_40, id("RespondHeartBid1.oneHeart _2D")),

                shows(Bid._1S, shape(4, 13), shape(Suit.Hearts, 0, 2), BID_7_40, ruleShow(1), id("RespondHeartBid1.oneHeart _1S")),

                shows(Bid._1NT, shape(Suit.Hearts, 0, 2), shape(Suit.Spades, 0, 3), BID_7_10, ruleShow(1), id("RespondHeartBid1.oneHeart _1NT")),

                //properties(new Call[]{Bid._3NT}, OpenHeartBid2::heart_3NT, false),
                //properties(new Call[]{Bid._3S}, OpenHeartBid2::heart_3S, false),
                //properties(new Call[]{Bid._4C}, OpenHeartBid2::heart_4C, false),
                //properties(new Call[]{Bid._4D}, OpenHeartBid2::heart_4D, false),
                //properties(new Call[]{Bid._3D}, OpenHeartBid2::heart_3D, false),
                //properties(new Call[]{Bid._3C}, OpenHeartBid2::heart_3C, false),
                //properties(new Call[]{Bid._2NT}, OpenHeartBid2::heart_2NT, false),
                //properties(new Call[]{Bid._2S}, OpenHeartBid2::heart_2S, false),
                //properties(new Call[]{Bid._2H}, OpenHeartBid2::heart_2H, false),
                //properties(new Call[]{Bid._2D}, OpenHeartBid2::heart_2D, false),
                //properties(new Call[]{Bid._2C}, OpenHeartBid2::heart_2C, false),
                //properties(new Call[]{Bid._1NT}, OpenHeartBid2::heart_1NT, false),
                //properties(new Call[]{Bid._1S}, OpenHeartBid2::heart_1S, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


}
