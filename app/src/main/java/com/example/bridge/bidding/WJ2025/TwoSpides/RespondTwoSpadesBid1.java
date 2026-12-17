package com.example.bridge.bidding.WJ2025.TwoSpides;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondTwoSpadesBid1 extends WJ2025 {

    public static final HandConstraint BID_7_9 = highCardPoints(7, 9);
    public static final HandConstraint BID_6_7 = highCardPoints(6, 7);
    public static final HandConstraint BID_10_14 = highCardPoints(10, 14);
    public static final HandConstraint BID_15_34 = highCardPoints(15, 34);

    public static PositionCalls twoSpades(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 0, 2), BID_10_14, note("Natural invite"), ruleShow(1), id("RespondTwoSpadesBid1.twoSpades _3H")),
                shows(Bid._3S, fit(8), setTrumpColor(Suit.Spades), BID_6_7, note("Block"), ruleShow(1), id("RespondTwoSpadesBid1.twoSpades _3S")),
                shows(Bid._3D, shape(Suit.Spades, 3, 13), setTrumpColor(Suit.Spades), BID_10_14, note("Invite with support"), ruleShow(1), id("RespondTwoSpadesBid1.twoSpades _3D")),

                shows(Bid._2H, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 0, 2), BID_7_9, note("Natural with my suit"), ruleShow(1), id("RespondTwoSpadesBid1.twoSpades _3D")),

                shows(Bid._3C, shape(Suit.Clubs, 3, 13), shape(Suit.Spades, 0, 2), BID_7_9, note("Show your suit, pass with clubs"), ruleShow(1), id("RespondTwoSpadesBid1.twoSpades _3C")),
                shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoSpadesBid1.twoSpades _3C")),

                properties(new Call[]{Bid._3H}, OpenTwoSpadesBid2::twoSpades_3H, false),
                properties(new Call[]{Bid._3S}, OpenTwoSpadesBid2::twoSpades_3S, false),
                properties(new Call[]{Bid._3D}, OpenTwoSpadesBid2::twoSpades_3D, false),

                properties(new Call[]{Bid._3C}, OpenTwoSpadesBid2::twoSpades_3C, false),
                properties(new Call[]{Bid._2NT}, OpenTwoSpadesBid2::twoSpades_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
