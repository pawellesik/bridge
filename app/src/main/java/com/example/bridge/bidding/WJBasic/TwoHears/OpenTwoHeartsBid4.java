package com.example.bridge.bidding.WJBasic.TwoHears;

import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.WJ.CompeteWJ2025;
import com.example.bridge.bidding.WJ.RecursionWJ2025;
import com.example.bridge.bidding.WJ.WJ2025;

public class OpenTwoHeartsBid4 extends WJ2025 {

    public static PositionCalls twoDiamonds_4C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
