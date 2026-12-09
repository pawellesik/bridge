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

    public static PositionCalls twoDiamonds_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4H, shape(Suit.Hearts, 6, 13), ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_4D _4H")),
                shows(Bid._4S, shape(Suit.Spades, 6, 13), ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_4D _4S")),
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
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
