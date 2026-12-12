package com.example.bridge.bidding.WJ2025.TwoHears;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.TwoDiamods.OpenTwoDiamonds2;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondTwoHeartsBid1 extends WJ2025 {

    public static final HandConstraint RESPOND_15_16 = highCardPoints(15, 16);
    public static final HandConstraint RESPOND_0_7 = highCardPoints(0, 7);
    public static final HandConstraint RESPOND_0_9 = highCardPoints(0, 9);
    public static final HandConstraint RESPOND_17_34 = highCardPoints(17, 34);
    public static final HandConstraint RESPOND_10_14 = highCardPoints(10, 14);
    public static final HandConstraint RESPOND_15_34 = highCardPoints(15, 34);

    public static PositionCalls twoDiamonds(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2H, RESPOND_0_9, betterThan(Suit.Hearts, Suit.Spades), note("pass with hearts"), ruleShow(1), id("RespondTwoDiamondsBid1.twoDiamonds _2H")),

                //properties(new Call[]{Bid._2S}, OpenTwoDiamonds2::twoDiamonds_2S, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
