package com.example.bridge.bidding.WJ2025.TwoDiamods;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class OpenTwoDiamonds3 extends WJ2025 {

    public static PositionCalls twoDiamonds_2NT_3C_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, shape(Suit.Spades, 6, 13), transferSuit(Suit.Spades), note("transfer"), ruleShow(1), id("OpenTwoDiamonds3.twoDiamonds_2NT_3C_3D _3H")),
                shows(Bid._3NT, shape(Suit.Hearts, 6, 13), shape(Suit.Spades, 0, 1), ruleShow(1), id("OpenTwoDiamonds3.twoDiamonds_2NT_3C_3D _3NT")),
                shows(Bid._4C, shape(Suit.Hearts, 6, 13), shape(Suit.Clubs, 0, 1), ruleShow(1), id("OpenTwoDiamonds3.twoDiamonds_2NT_3C_3D _4C")),
                shows(Bid._4D, shape(Suit.Hearts, 6, 13), shape(Suit.Diamonds, 0, 1), ruleShow(1), id("OpenTwoDiamonds3.twoDiamonds_2NT_3C_3D _4D")),
                shows(Bid._3S, shape(Suit.Hearts, 6, 13), shape(Suit.Diamonds, 2, 13), shape(Suit.Clubs, 2, 13), shape(Suit.Spades, 2, 13), transferSuit(Suit.Hearts), note("transfer"), ruleShow(1), id("OpenTwoDiamonds3.twoDiamonds_2NT_3C_3D _3S")),

                properties(new Call[]{Bid._3H}, RespondTwoDiamondsBid3::twoDiamonds_2NT_3C_3D_3H, true),
                properties(new Call[]{Bid._3NT, Bid._4C, Bid._4D}, RespondTwoDiamondsBid3::twoDiamonds_2NT_3C_3D_3NT4C4D, true),
                properties(new Call[]{Bid._3S}, RespondTwoDiamondsBid3::twoDiamonds_2NT_3C_3D_3S, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

}
