package com.example.bridge.bidding.WJ2025.TwoSpides;

import com.example.bridge.bidding.Conventions.BlackwoodWJ2025;
import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondTwoSpadesBid2 extends WJ2025 {

    public static final HandConstraint RESPOND_17_34 = highCardPoints(17, 34);

    public static PositionCalls twoSpades_2NT_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4C, shape(Suit.Spades, 3, 13), setTrumpColor(Suit.Spades), RESPOND_17_34, note("strong spades agreement"), ruleShow(1), id("RespondTwoSpadesBid2.twoSpades_2NT_3S _4C")),
                shows(Bid._4D, shape(Suit.Diamonds, 3, 13), shape(Suit.Spades, 0, 2), setTrumpColor(Suit.Diamonds), RESPOND_17_34, note("strong diamonds agreement"), ruleShow(1), id("RespondTwoSpadesBid2.twoSpades_2NT_3S _4D")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoSpades_2NT_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4D, shape(Suit.Spades, 3, 13), setTrumpColor(Suit.Spades), RESPOND_17_34, note("strong spades agreement"), ruleShow(1), id("RespondTwoSpadesBid2.twoSpades_2NT_3H _4D")),
                shows(Bid._4C, shape(Suit.Clubs, 3, 13), shape(Suit.Spades, 0, 2), setTrumpColor(Suit.Clubs), RESPOND_17_34, note("strong clubs agreement"), ruleShow(1), id("RespondTwoSpadesBid2.twoSpades_2NT_3H _4C")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


    public static PositionCalls twoSpades_2NT_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4D, shape(Suit.Diamonds, 3, 13), shape(Suit.Spades, 0, 2), RESPOND_17_34, setTrumpColor(Suit.Diamonds), ruleShow(1), id("RespondTwoSpadesBid2.twoSpades_2NT_3D _4D")),
                shows(Bid._3S, shape(Suit.Spades, 3, 13), setTrumpColor(Suit.Spades), ruleShow(1), id("RespondTwoSpadesBid2.twoSpades_2NT_3D _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 0, 2), RESPOND_17_34, ruleShow(1), id("RespondTwoSpadesBid2.twoSpades_2NT_3D _3H")),
                shows(Bid._3S, betterThan(Suit.Spades, Suit.Diamonds), setTrumpColor(Suit.Spades), id("RespondTwoSpadesBid2.twoSpades_2NT_3D _3S")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoSpades_2NT_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4C, shape(Suit.Clubs, 3, 13), shape(Suit.Spades, 0, 2), RESPOND_17_34, setTrumpColor(Suit.Clubs), ruleShow(1), id("RespondTwoSpadesBid2.twoSpades_2NT_3C _4C")),
                shows(Bid._3S, shape(Suit.Spades, 3, 13), setTrumpColor(Suit.Spades), ruleShow(1), id("RespondTwoSpadesBid2.twoSpades_2NT_3C _3S")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 0, 2), shape(Suit.Clubs, 0, 2), RESPOND_17_34, ruleShow(1), id("RespondTwoSpadesBid2.twoSpades_2NT_3C _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 0, 2), shape(Suit.Clubs, 0, 2), RESPOND_17_34, ruleShow(1), id("RespondTwoSpadesBid2.twoSpades_2NT_3C _3D")),
                shows(Bid._3S, betterThan(Suit.Spades, Suit.Clubs), setTrumpColor(Suit.Spades), id("RespondTwoSpadesBid2.twoSpades_2NT_3C _3S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
