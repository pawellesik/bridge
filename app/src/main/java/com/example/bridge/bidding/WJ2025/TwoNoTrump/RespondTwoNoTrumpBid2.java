package com.example.bridge.bidding.WJ2025.TwoNoTrump;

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

public class RespondTwoNoTrumpBid2 extends WJ2025 {
    public static final HandConstraint RESPOND_18_34 = highCardPoints(18, 34);
    public static final HandConstraint RESPOND_15_17 = highCardPoints(15, 17);

    public static PositionCalls twoNoTrump_3H_4S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._5H, shape(Suit.Hearts, 5, 13), DECENT_PLUS_SUIT, id("RespondTwoNoTrumpBid2.twoNoTrump_3H_4S _4S")),
                shows(Bid._5C, betterThan(Suit.Clubs, Suit.Diamonds), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_4S _5C")),
                shows(Bid._5D, betterThan(Suit.Diamonds, Suit.Clubs), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_4S _5D")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoNoTrump_3H_4H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4S, shape(Suit.Spades, 5, 13), DECENT_PLUS_SUIT, id("RespondTwoNoTrumpBid2.twoNoTrump_3H_4H _4S")),

                shows(Bid._5C, betterThan(Suit.Clubs, Suit.Diamonds), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_4H _5C")),
                shows(Bid._5D, betterThan(Suit.Diamonds, Suit.Clubs), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_4H _5D")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoNoTrump_3H_4C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4H, shape(Suit.Hearts, 7, 13), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_4C _4H")),
                shows(Bid._4S, shape(Suit.Spades, 7, 13), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_4C _4S")),
                shows(Bid._5C, shape(Suit.Clubs, 2,13), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_4C _5C")),
                shows(Bid._5D, shape(Suit.Diamonds, 3, 13), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_4C _5D")),//nie powinno byc mozliwe
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoNoTrump_3H_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4H, shape(Suit.Hearts, 7, 13), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_3NT _4H")),
                shows(Bid._4S, shape(Suit.Spades, 7, 13), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_3NT _4S")),
                shows(Bid._5D, shape(Suit.Diamonds, 2,13), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_4D _5D")),
                shows(Bid._5C, shape(Suit.Clubs, 3, 13), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_3NT _5C")),//nie powinno byc mozliwe
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoNoTrump_3H_3NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4S, shape(Suit.Spades, 6, 13), DECENT_PLUS_SUIT, id("RespondTwoNoTrumpBid2.twoNoTrump_3H_3NT _4S")),
                shows(Call.PASS, stopped(Suit.Hearts), stopped(Suit.Spades), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_3NT _pass")),
                shows(Bid._4C, shape(Suit.Clubs, 2, 2), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_3NT _4C")),
                shows(Bid._4D, shape(Suit.Diamonds, 2, 2), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_3NT _4D")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoNoTrump_3H_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._4H, shape(Suit.Hearts, 6, 13), DECENT_PLUS_SUIT, id("RespondTwoNoTrumpBid2.twoNoTrump_3H_3S _4H")),
                shows(Bid._3NT, stopped(Suit.Hearts), stopped(Suit.Spades), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_3S _3NT")),
                shows(Bid._4C, shape(Suit.Clubs, 2, 2), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_3S _4C")),
                shows(Bid._4D, shape(Suit.Diamonds, 2, 2), id("RespondTwoNoTrumpBid2.twoNoTrump_3H_3S _4D")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoNoTrump_3S_3NT(PositionState ps) {//todo
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4C, shape(Suit.Clubs, 3, 13), RESPOND_15_17, ruleShow(1), id("RespondTwoNoTrumpBid2.twoNoTrump_3S_3NT _4C")),
                shows(Bid._4D, shape(Suit.Diamonds, 3, 13), RESPOND_15_17, ruleShow(1), id("RespondTwoNoTrumpBid2.twoNoTrump_3S_3NT _4D")),

                shows(Bid._5C, shape(Suit.Clubs, 3, 13), RESPOND_18_34, ruleShow(1), id("RespondTwoNoTrumpBid2.twoNoTrump_3S_3NT _5C")),
                shows(Bid._5D, shape(Suit.Diamonds, 3, 13), RESPOND_18_34, ruleShow(1), id("RespondTwoNoTrumpBid2.twoNoTrump_3S_3NT _5D")),

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

}
