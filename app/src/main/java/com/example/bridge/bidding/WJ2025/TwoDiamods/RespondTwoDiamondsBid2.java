package com.example.bridge.bidding.WJ2025.TwoDiamods;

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

public class RespondTwoDiamondsBid2 extends WJ2025 {

    public static PositionCalls twoDiamonds_4C_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4H, ruleShow(1), id("RespondTwoDiamondsBid2.twoDiamonds_4C_4D _4H")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_4C_4H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4S, ruleShow(1), id("RespondTwoDiamondsBid2.twoDiamonds_4C_4H _4S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_3C_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 2, 13), id("RespondTwoDiamondsBid2.twoDiamonds_3C_3D _3H")),
                shows(Bid._3H, shape(Suit.Hearts, 2, 13), id("RespondTwoDiamondsBid2.twoDiamonds_3C_3D _3H")),
                shows(Bid._3NT, shape(Suit.Hearts, 0, 1), id("RespondTwoDiamondsBid2.twoDiamonds_3C_3D _3NT")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_3C_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 2, 13), id("RespondTwoDiamondsBid2.twoDiamonds_3C_3H _3S")),
                shows(Bid._3NT, shape(Suit.Spades, 0, 1), id("RespondTwoDiamondsBid2.twoDiamonds_3C_3H _3NT")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_2NT_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 6, 13), ruleShow(1), id("RespondTwoDiamondsBid2.twoDiamonds_2NT_3C _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 6, 13), ruleShow(1), id("RespondTwoDiamondsBid2.twoDiamonds_2NT_3C _3H")),
                shows(Bid._4D, shape(Suit.Diamonds, 7, 13), ruleShow(1), id("RespondTwoDiamondsBid2.twoDiamonds_2NT_3C _4D")),
                shows(Bid._4C, shape(Suit.Clubs, 7, 13), ruleShow(1), id("RespondTwoDiamondsBid2.twoDiamonds_2NT_3C _4C")),

                shows(Bid._3D, note("show you color"), ruleShow(1), id("RespondTwoDiamondsBid2.twoDiamonds_2NT_3C _3D")),

                properties(new Call[]{Bid._3D}, OpenTwoDiamonds3::twoDiamonds_2NT_3C_3D, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
    public static PositionCalls twoDiamonds_2NT_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 2,13), setTrumpColor(Suit.Hearts), id("RespondTwoDiamondsBid2.twoDiamonds_2NT_3D 3H")),
                shows(Bid._3S, shape(Suit.Spades, 5,13), id("RespondTwoDiamondsBid2.twoDiamonds_2NT_3D 3S")),
                shows(Call.PASS, shape(Suit.Diamonds, 5,13), id("RespondTwoDiamondsBid2.twoDiamonds_2NT_3D 3D")),
                shows(Bid._3NT, id("RespondTwoDiamondsBid2.twoDiamonds_2NT_3D 3NT")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_2NT_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 2,13), setTrumpColor(Suit.Spades), id("RespondTwoDiamondsBid2.twoDiamonds_2NT_3D 3S")),
                shows(Bid._3NT, id("RespondTwoDiamondsBid2.twoDiamonds_2NT_3D 3NT")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
