package com.example.bridge.bidding.WJ2025.TwoHears;

import com.example.bridge.bidding.Conventions.BlackwoodWJ2025;
import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.TwoDiamods.RespondTwoDiamondsBid2;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class OpenTwoHearts2 extends WJ2025 {
    public static final HandConstraint OPEN_9_11 = highCardPoints(9, 11);
    public static final HandConstraint OPEN_6_8 = highCardPoints(6, 8);

    public static PositionCalls twoHearts_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoHearts_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoHearts_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoHearts_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Call.PASS, shape(Suit.Clubs, 5, 13), ruleShow(1), id("OpenTwoDiamonds2.twoHearts_3C _pass")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), ruleShow(1), id("OpenTwoDiamonds2.twoHearts_3D _pass")),
                //properties(new Call[]{Bid._3D}, RespondTwoHeartsBid2::twoHearts_3C_3D, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoHearts_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, OPEN_9_11, shape(Suit.Hearts, 5, 13), shape(Suit.Diamonds, 5, 13), ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_2NT _3S")),
                shows(Bid._3H, OPEN_9_11, shape(Suit.Hearts, 5, 13), shape(Suit.Clubs, 5, 13), ruleShow(1), id("OpenTwoDiamonds2.twoDiamonds_2NT _3H")),
                shows(Bid._3D, OPEN_6_8, shape(Suit.Hearts, 5, 13), shape(Suit.Diamonds, 5, 13), ruleShow(1), id("OpenTwoDiamonds2.twoHearts_2NT _3D")),
                shows(Bid._3C, OPEN_6_8, shape(Suit.Hearts, 5, 13), shape(Suit.Clubs, 5, 13), ruleShow(1), id("OpenTwoDiamonds2.twoHearts_2NT _3C")),

                properties(new Call[]{Bid._3S}, RespondTwoHeartsBid2::twoHearts_2NT_3S, true),
                properties(new Call[]{Bid._3H}, RespondTwoHeartsBid2::twoHearts_2NT_3H, true),
                properties(new Call[]{Bid._3D}, RespondTwoHeartsBid2::twoHearts_2NT_3D, false),
                properties(new Call[]{Bid._3C}, RespondTwoHeartsBid2::twoHearts_2NT_3C, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
