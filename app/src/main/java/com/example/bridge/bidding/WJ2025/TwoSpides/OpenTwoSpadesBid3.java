package com.example.bridge.bidding.WJ2025.TwoSpides;

import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class OpenTwoSpadesBid3 extends WJ2025 {
    public static final HandConstraint OPEN_9_11 = highCardPoints(9, 11);
    public static final HandConstraint OPEN_6_8 = highCardPoints(6, 8);

    public static PositionCalls twoDiamonds_4C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._4H, shape(Suit.Spades, 6, 13), note("transfer"), ruleShow(1), id("OpenTwoDiamondsBid2.twoDiamonds_4C _4C")),
                //properties(new Call[]{Bid._4H}, RespondTwoDiamondsBid2::twoDiamonds_4C_4H, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
