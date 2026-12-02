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

public class RespondTwoClubsBid2 extends WJ2025 {

    public static final HandConstraint RESPOND_14_16 = highCardPoints(14, 16);
    public static final HandConstraint RESPOND_17_17 = highCardPoints(17, 17);

    public static PositionCalls twoClubs_3D_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._3S, RESPOND_14_16, ruleShow(1), id("RespondTwoClubsBid1.twoClubs_3D_3H _3S")),
                shows(Bid._4S, RESPOND_17_17, ruleShow(1), id("RespondTwoClubsBid1.twoClubs_3D_3H _4S")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_3D_4H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4S, ruleShow(1), id("RespondTwoClubsBid1.twoClubs_3D_4H _4S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_3C_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._3H, RESPOND_14_16, ruleShow(1), id("RespondTwoClubsBid1.twoClubs_3C_3D _3H")),
                shows(Bid._4H, RESPOND_17_17, ruleShow(1), id("RespondTwoClubsBid1.twoClubs_3C_3D _4H")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_3C_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4H, ruleShow(1), id("RespondTwoClubsBid1.twoClubs_3C_4D _4H")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
