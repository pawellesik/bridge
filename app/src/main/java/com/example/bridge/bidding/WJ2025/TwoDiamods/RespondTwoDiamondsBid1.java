package com.example.bridge.bidding.WJ2025.TwoDiamods;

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
    public static PositionCalls twoDiamonds(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                //shows(Bid._3H, shape(Suit.Hearts, 4, 13), RESPOND_8_13, setTrumpColor(Suit.Hearts), note("block"), ruleShow(1), id("RespondTwoClubsBid1.twoClubs _3H")),

                //properties(new Call[]{Bid._3D}, OpenTwoClubs2::twoClubs_3D, true),

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
