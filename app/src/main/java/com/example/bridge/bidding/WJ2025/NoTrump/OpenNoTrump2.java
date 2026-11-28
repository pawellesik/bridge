package com.example.bridge.bidding.WJ2025.NoTrump;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.Spade.OpenSpadeBid2;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class OpenNoTrump2 extends WJ2025 {

    public static PositionCalls oneNT_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4H, setTrumpColor(Suit.Hearts), ruleShow(1), id("RespondNoTrump1.oneNT_4D _4H")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_4H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4S, setTrumpColor(Suit.Spades), ruleShow(1), id("RespondNoTrump1.oneNT_4H _4S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4H, shape(Suit.Clubs, 4,13), shape(Suit.Diamonds, 4,13), shape(Suit.Hearts, 0,3), ruleShow(1), id("RespondNoTrump1.oneNT_3H _4H")),

                shows(Bid._4NT, shape(Suit.Clubs, 4,13), shape(Suit.Diamonds, 4,13), ruleShow(1), id("RespondNoTrump1.oneNT_3H _4NT")),

                properties(new Call[]{Bid._4NT}, RespondNoTrump2::oneNT_3H_4NT, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        return choices;
    }
}
