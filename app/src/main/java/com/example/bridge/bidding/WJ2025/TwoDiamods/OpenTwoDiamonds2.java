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
    public static final HandConstraint OPEN_9_11 = highCardPoints(9, 11);
    public static final HandConstraint OPEN_6_8 = highCardPoints(6, 8);

    public static PositionCalls twoDiamonds_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4H, shape(Suit.Hearts, 6, 13), setTrumpColor(Suit.Hearts), ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_4D _4H")),
                shows(Bid._4S, shape(Suit.Spades, 6, 13), setTrumpColor(Suit.Spades), ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_4D _4S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_4C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4D, shape(Suit.Hearts, 6, 13), note("transfer"), ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_4C _4C")),
                shows(Bid._4H, shape(Suit.Spades, 6, 13), note("transfer"), ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_4C _4C")),
                properties(new Call[]{Bid._4D}, RespondTwoDiamondsBid2::twoDiamonds_4C_4D, true),
                properties(new Call[]{Bid._4H}, RespondTwoDiamondsBid2::twoDiamonds_4C_4H, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 6, 13), id("OpenTwoDiamonds2.twoDiamonds_3H _3S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4S, shape(Suit.Spades, 6, 13), OPEN_9_11, id("OpenTwoDiamonds2.twoDiamonds_3D _4S")),
                shows(Bid._4H, shape(Suit.Hearts, 6, 13), OPEN_9_11, id("OpenTwoDiamonds2.twoDiamonds_3D _4H")),
                shows(Bid._3S, shape(Suit.Spades, 6, 13), OPEN_6_8, id("OpenTwoDiamonds2.twoDiamonds_3D _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), OPEN_6_8, id("OpenTwoDiamonds2.twoDiamonds_3D _3H")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3D, shape(Suit.Hearts, 6, 13), note("transfer"), ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_3C _3D")),
                shows(Bid._3H, shape(Suit.Spades, 6, 13), note("transfer"), ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_3C _3H")),
                properties(new Call[]{Bid._3D}, RespondTwoDiamondsBid2::twoDiamonds_3C_3D, true),
                properties(new Call[]{Bid._3H}, RespondTwoDiamondsBid2::twoDiamonds_3C_3H, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3C, OPEN_9_11, ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_2NT _3C")),
                shows(Bid._3D, OPEN_6_8, shape(Suit.Hearts, 6, 13), ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_2NT _3D")),
                shows(Bid._3H, OPEN_6_8, shape(Suit.Spades, 6, 13), ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_2NT _3H")),

                properties(new Call[]{Bid._3C}, RespondTwoDiamondsBid2::twoDiamonds_2NT_3C, true),
                properties(new Call[]{Bid._3D}, RespondTwoDiamondsBid2::twoDiamonds_2NT_3D, true),
                properties(new Call[]{Bid._3H}, RespondTwoDiamondsBid2::twoDiamonds_2NT_3H, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Call.PASS, shape(Suit.Spades,6,13), id("OpenTwoDiamonds2.twoDiamonds_2S _pass")),
                shows(Bid._3H, shape(Suit.Hearts,6,13), id("OpenTwoDiamonds2.twoDiamonds_2S _3H")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
