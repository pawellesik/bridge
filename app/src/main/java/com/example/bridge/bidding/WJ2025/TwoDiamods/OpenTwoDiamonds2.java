package com.example.bridge.bidding.WJ2025.TwoDiamods;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.TwoClubs.RespondTwoClubsBid2;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class OpenTwoDiamonds2 extends WJ2025 {


    public static PositionCalls twoDiamonds_(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._3H, OPEN_6_8, setTrumpColor(Suit.Spades), note("transfer"), ruleShow(1), id("OpenTwoClubs2.twoClubs_3D _3H")),
                //properties(new Call[]{Bid._4H}, RespondTwoClubsBid2::twoClubs_3D_4H, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
