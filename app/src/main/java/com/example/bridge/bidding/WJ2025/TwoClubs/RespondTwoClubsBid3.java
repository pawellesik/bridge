package com.example.bridge.bidding.WJ2025.TwoClubs;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondTwoClubsBid3 extends WJ2025 {


        public static PositionCalls twoClubs_2NT_3C_3D_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(

                shows(Bid._4D, stopped(Suit.Diamonds), shape(Suit.Hearts, 4, 13), setTrumpColor(Suit.Hearts), ruleShow(1), id("RespondTwoClubsBid1.twoClubs_2NT_3C_3D_3H _4D")),
                shows(Bid._4C, stopped(Suit.Clubs), shape(Suit.Hearts, 4, 13), setTrumpColor(Suit.Hearts), ruleShow(1), id("RespondTwoClubsBid1.twoClubs_2NT_3C_3D_3H _4C")),

                shows(Bid._3S, shape(Suit.Spades, 4, 13), setTrumpColor(Suit.Spades), ruleShow(1), id("RespondTwoClubsBid1.twoClubs_2NT_3C_3D_3H _3S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2NT_3C_3D_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4D, betterThan(Suit.Spades, Suit.Hearts), setTrumpColor(Suit.Spades), ruleShow(1), id("RespondTwoClubsBid1.twoClubs_2NT_3C_3D_3H _4D")),
                shows(Bid._4C, betterThan(Suit.Hearts, Suit.Spades), setTrumpColor(Suit.Hearts), ruleShow(1), id("RespondTwoClubsBid1.twoClubs_2NT_3C_3D_3H _4C")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

}
