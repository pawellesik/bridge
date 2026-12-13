package com.example.bridge.bidding.WJ2025.TwoHears;

import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondTwoHeartsBid3 extends WJ2025 {

    public static PositionCalls twoHearts(PositionState ps) {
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
