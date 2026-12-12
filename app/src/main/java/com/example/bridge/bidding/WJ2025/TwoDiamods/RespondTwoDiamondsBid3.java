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

public class RespondTwoDiamondsBid3 extends WJ2025 {

    public static PositionCalls twoDiamonds_2NT_3C_3D_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                //shows(Bid._3S, shape(Suit.Spades, 2,13), id("RespondTwoDiamondsBid3.twoDiamonds_2NT_3C_3D_3H _3S")),
                //properties(new Call[]{Bid._3S}, OpenTwoDiamonds4::twoDiamonds_2NT_3C_3D_3H_3S, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_2NT_3C_3D_3NT4C4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                //shows(Bid._4H, id("RespondTwoDiamondsBid3.twoDiamonds_2NT_3C_3D_3NT4C4D _3S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoDiamonds_2NT_3C_3D_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Bid._3NT, shape(Suit.Hearts, 0, 1), id("RespondTwoDiamondsBid3.twoDiamonds_2NT_3C_3D_3S _3NT")),
                shows(Bid._4H, id("RespondTwoDiamondsBid3.twoDiamonds_2NT_3C_3D_3NT4C4D _4H")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

}
