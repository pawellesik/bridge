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
import com.example.bridge.bidding.WJ2025.TwoClubs.OpenTwoClubs2;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondTwoDiamondsBid1 extends WJ2025 {

    public static final HandConstraint RESPOND_15_16 = highCardPoints(15, 16);
    public static final HandConstraint RESPOND_0_7 = highCardPoints(0, 7);
    public static final HandConstraint RESPOND_0_9 = highCardPoints(0, 9);
    public static final HandConstraint RESPOND_17_34 = highCardPoints(17, 34);
    public static final HandConstraint RESPOND_10_14 = highCardPoints(10, 14);
    public static final HandConstraint RESPOND_15_34 = highCardPoints(15, 34);

    public static PositionCalls twoDiamonds(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4D, RESPOND_17_34, shape(Suit.Spades, 2, 13), shape(Suit.Hearts, 2, 13), note("show your suit"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _4D")),
                shows(Bid._4C, RESPOND_15_16, shape(Suit.Spades, 2, 13), shape(Suit.Hearts, 2, 13), note("show your suit with a transfer"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _4C")),
                shows(Bid._3S, RESPOND_15_16, shape(Suit.Spades, 5, 13), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _3S")),
                shows(Bid._3H, RESPOND_0_7, shape(Suit.Spades, 2, 13), shape(Suit.Hearts, 2, 13), note("block with support for both majors"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _3H")),
                shows(Bid._3D, RESPOND_10_14, shape(Suit.Spades, 2, 13), shape(Suit.Hearts, 2, 13), note("invite with support for both majors"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _3D")),
                shows(Bid._3C, RESPOND_10_14, note("show your suit with a transfer"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _3C")),

                shows(Bid._2NT, RESPOND_15_34, note("forsing bid"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _2NT")),

                shows(Bid._2S, RESPOND_0_9, betterThan(Suit.Spades, Suit.Hearts), note("pass with spades"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _2S")),
                shows(Bid._2H, RESPOND_0_9, betterThan(Suit.Hearts, Suit.Spades), note("pass with hearts"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _2H")),


                properties(new Call[]{Bid._4D}, OpenTwoDiamonds2::twoDiamonds_4D, true),
                properties(new Call[]{Bid._4C}, OpenTwoDiamonds2::twoDiamonds_4C, true),
                properties(new Call[]{Bid._3S}, OpenTwoDiamonds2::twoDiamonds_3S, false),
                properties(new Call[]{Bid._3H}, OpenTwoDiamonds2::twoDiamonds_3H, false),
                properties(new Call[]{Bid._3D}, OpenTwoDiamonds2::twoDiamonds_3D, true),
                properties(new Call[]{Bid._3C}, OpenTwoDiamonds2::twoDiamonds_3C, true),
                properties(new Call[]{Bid._2NT}, OpenTwoDiamonds2::twoDiamonds_2NT, true),
                properties(new Call[]{Bid._2S}, OpenTwoDiamonds2::twoDiamonds_2S, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
