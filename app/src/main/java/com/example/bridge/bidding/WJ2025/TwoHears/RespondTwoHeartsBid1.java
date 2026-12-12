package com.example.bridge.bidding.WJ2025.TwoHears;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.TwoDiamods.OpenTwoDiamonds2;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondTwoHeartsBid1 extends WJ2025 {

    public static final HandConstraint RESPOND_7_13 = highCardPoints(7, 13);
    public static final HandConstraint RESPOND_0_7 = highCardPoints(0, 7);
    public static final HandConstraint RESPOND_10_14 = highCardPoints(10, 14);
    public static final HandConstraint RESPOND_15_34 = highCardPoints(15, 34);

    public static PositionCalls twoHearts(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 0, 2), RESPOND_10_14, note("natural invite"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3S")),
                shows(Bid._3H, fit(8), setTrumpColor(Suit.Hearts), RESPOND_0_7, note("block"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3H")),
                shows(Bid._3D, shape(Suit.Hearts, 3, 13), setTrumpColor(Suit.Hearts), RESPOND_10_14, note("invite with support"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3D")),

                shows(Bid._2S, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 0, 2), RESPOND_7_13, note("natural with my color"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3D")),

                shows(Bid._3C, shape(Suit.Clubs, 3, 13), shape(Suit.Hearts, 0, 2), RESPOND_7_13, note("show you suit, pass with clubs"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                shows(Bid._2NT, RESPOND_15_34, note("forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),

                properties(new Call[]{Bid._3S}, OpenTwoHearts2::twoHearts_3S, false),
                properties(new Call[]{Bid._3H}, OpenTwoHearts2::twoHearts_3H, false),
                properties(new Call[]{Bid._3D}, OpenTwoHearts2::twoHearts_3D, false),

                properties(new Call[]{Bid._3C}, OpenTwoHearts2::twoHearts_3C, false),
                properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
