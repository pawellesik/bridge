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

    public static final HandConstraint RESPOND_14_15 = highCardPoints(14, 15);
    public static final HandConstraint RESPOND_16_16 = highCardPoints(16, 16);

    public static PositionCalls twoClubs_3D_3H(PositionState ps) {

        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._3S, RESPOND_14_15, ruleShow(1), id("RespondTwoClubsBid2.twoClubs_3D_3H _3S")),
                shows(Bid._4S, RESPOND_16_16, ruleShow(1), id("RespondTwoClubsBid2.twoClubs_3D_3H _4S")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_3D_4H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4S, ruleShow(1), id("RespondTwoClubsBid2.twoClubs_3D_4H _4S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_3C_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._3H, RESPOND_14_15, ruleShow(1), id("RespondTwoClubsBid2.twoClubs_3C_3D _3H")),
                shows(Bid._4H, RESPOND_16_16, ruleShow(1), id("RespondTwoClubsBid2.twoClubs_3C_3D _4H")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_3C_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4H, ruleShow(1), id("RespondTwoClubsBid2.twoClubs_3C_4D _4H")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2NT_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4C, setTrumpColor(Suit.Hearts), betterThan(Suit.Hearts, Suit.Spades), ruleShow(1), id("RespondTwoClubsBid2.twoClubs_2NT_3S _4C")),
                shows(Bid._4D, setTrumpColor(Suit.Spades), betterThan(Suit.Spades, Suit.Hearts), ruleShow(1), id("RespondTwoClubsBid2.twoClubs_2NT_3S _4D")),
                properties(new Call[]{Bid._4C}, OpenTwoClubs3::twoClubs_2NT_3S_4C, true),
                properties(new Call[]{Bid._4D}, OpenTwoClubs3::twoClubs_2NT_3S_4D, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2NT_4C4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4NT, setTrumpColor(Suit.Hearts), betterThan(Suit.Hearts, Suit.Spades), shape(Suit.Hearts, 5,13), ruleShow(1), id("RespondTwoClubsBid2.twoClubs_2NT_4C4D _4NT")),
                shows(Bid._5C, setTrumpColor(Suit.Spades), betterThan(Suit.Spades, Suit.Hearts), shape(Suit.Spades, 5,13), ruleShow(1), id("RespondTwoClubsBid2.twoClubs_2NT_4C4D _5C")),
                properties(new Call[]{Bid._4NT}, OpenTwoClubs3::twoClubs_2NT_4C4D_4NT, true),
                properties(new Call[]{Bid._5C}, OpenTwoClubs3::twoClubs_2NT_4C4D_5C, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2NT_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(

                shows(Bid._3D, note("second ask"), ruleShow(1), id("RespondTwoClubsBid2.twoClubs_2NT_3C _3D")),
                properties(new Call[]{Bid._3D}, OpenTwoClubs3::twoClubs_2NT_3C_3D, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
