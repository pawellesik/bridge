package com.example.bridge.bidding.WJ2025.TwoClubs;

import com.example.bridge.bidding.Conventions.BlackwoodWJ2025;
import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class OpenTwoClubs3 extends WJ2025 {
    public static PositionCalls twoClubs_2NT_3S_4C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4H, id("RespondTwoClubsBid1.twoClubs_2NT_3S_4C _4H")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2NT_3S_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4S, id("RespondTwoClubsBid1.twoClubs_2NT_3S_4D _4S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2NT_4C4D_4NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._5H, id("RespondTwoClubsBid1.twoClubs_2NT_4C4D_4NT _5H")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2NT_4C4D_5C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._5S, id("RespondTwoClubsBid1.twoClubs_2NT_4C4D_5C _5S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2NT_3C_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3H, betterThan(Suit.Spades, Suit.Hearts), shape(Suit.Spades, 5,13), ruleShow(1), id("OpenTwoClubs3.twoClubs_2NT_3C_3D _3H")),
                shows(Bid._3S, betterThan(Suit.Hearts, Suit.Spades), shape(Suit.Hearts, 5,13), ruleShow(1), id("OpenTwoClubs3.twoClubs_2NT_3C_3D _3S")),

                properties(new Call[]{Bid._3H}, RespondTwoClubsBid3::twoClubs_2NT_3C_3D_3H, true),
                properties(new Call[]{Bid._3S}, RespondTwoClubsBid3::twoClubs_2NT_3C_3D_3S, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

}
