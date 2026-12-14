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
import com.example.bridge.bidding.WJ2025.TwoHears.RespondTwoHeartsBid2;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class OpenTwoNoTrumpBid2 extends WJ2025 {


    public static PositionCalls twoNoTrump_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4C, shape(Suit.Clubs, 6, 8), shape6511(Suit.Clubs), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump_3H _4C")),
                shows(Bid._4D, shape(Suit.Diamonds, 6, 8), shape6511(Suit.Diamonds), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump_3H _4D")),

                shows(Bid._4S, shape(Suit.Spades, 0, 0), note("renons"), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump_3H _4S")),
                shows(Bid._4H, shape(Suit.Hearts, 0, 0), note("renons"), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump_3H _4H")),

                shows(Bid._3NT, shape(Suit.Hearts, 0, 1), note("heart shortness"), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump_3H _3NT")),
                shows(Bid._3S, shape(Suit.Spades, 0, 1), note("spade shortness"), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump_3H _3S")),

                properties(new Call[]{Bid._4S}, RespondTwoNoTrumpBid2::twoNoTrump_3H_4S, true),
                properties(new Call[]{Bid._4H}, RespondTwoNoTrumpBid2::twoNoTrump_3H_4H, true),
                properties(new Call[]{Bid._4C}, RespondTwoNoTrumpBid2::twoNoTrump_3H_4C, true),
                properties(new Call[]{Bid._4D}, RespondTwoNoTrumpBid2::twoNoTrump_3H_4D, true),
                properties(new Call[]{Bid._3NT}, RespondTwoNoTrumpBid2::twoNoTrump_3H_3NT, true),
                properties(new Call[]{Bid._3S}, RespondTwoNoTrumpBid2::twoNoTrump_3H_3S, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoNoTrump_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump_3S _3NT")),
                properties(new Call[]{Bid._3NT}, RespondTwoNoTrumpBid2::twoNoTrump_3S_3NT, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
