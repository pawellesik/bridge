package com.example.bridge.bidding.WJ2025.TwoDiamods;

import static com.example.bridge.bidding.Tools.Bidder.highCardPoints;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondTwoDiamondsBid1 extends WJ2025 {

    public static final HandConstraint BID_15_16 = highCardPoints(15, 16);
    public static final HandConstraint BID_0_7 = highCardPoints(0, 7);
    public static final HandConstraint BID_0_9 = highCardPoints(0, 9);
    public static final HandConstraint BID_17_34 = highCardPoints(17, 34);
    public static final HandConstraint BID_10_14 = highCardPoints(10, 14);
    public static final HandConstraint BID_15_34 = highCardPoints(15, 34);

    public static PositionCalls twoDiamonds(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4D, BID_17_34, shape(Suit.Spades, 2, 13), shape(Suit.Hearts, 2, 13), note("Show your suit"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _4D")),
                shows(Bid._4C, BID_15_16, shape(Suit.Spades, 2, 13), shape(Suit.Hearts, 2, 13), note("Show your suit with a transfer"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _4C")),
                shows(Bid._3S, BID_15_16, shape(Suit.Spades, 5, 13), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _3S")),
                shows(Bid._3H, BID_0_7, shape(Suit.Spades, 2, 13), shape(Suit.Hearts, 2, 13), note("Block with support for both majors"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _3H")),
                shows(Bid._3D, BID_10_14, shape(Suit.Spades, 2, 13), shape(Suit.Hearts, 2, 13), note("Invite with support for both majors"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _3D")),
                shows(Bid._3C, BID_10_14, note("Show your suit with a transfer"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _3C")),

                shows(Bid._2NT, BID_15_34, note("Forcing bid"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _2NT")),

                shows(Bid._2S, BID_0_9, betterThan(Suit.Spades, Suit.Hearts), note("Pass with spades"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _2S")),
                shows(Bid._2H, BID_0_9, betterThan(Suit.Hearts, Suit.Spades), note("Pass with hearts"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _2H")),


                properties(new Call[]{Bid._4D}, OpenTwoDiamondsBid2::twoDiamonds_4D, true),
                properties(new Call[]{Bid._4C}, OpenTwoDiamondsBid2::twoDiamonds_4C, true),
                properties(new Call[]{Bid._3S}, OpenTwoDiamondsBid2::twoDiamonds_3S, false),
                properties(new Call[]{Bid._3H}, OpenTwoDiamondsBid2::twoDiamonds_3H, false),
                properties(new Call[]{Bid._3D}, OpenTwoDiamondsBid2::twoDiamonds_3D, true),
                properties(new Call[]{Bid._3C}, OpenTwoDiamondsBid2::twoDiamonds_3C, true),
                properties(new Call[]{Bid._2NT}, OpenTwoDiamondsBid2::twoDiamonds_2NT, true),
                properties(new Call[]{Bid._2S}, OpenTwoDiamondsBid2::twoDiamonds_2S, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
