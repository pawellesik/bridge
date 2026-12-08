package com.example.bridge.bidding.WJ2025.TwoClubs;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Range;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.Spade.OpenSpadeBid2;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondTwoClubsBid1 extends WJ2025 {
    public static final HandConstraint RESPOND_14_16 = highCardPoints(14, 16);
    public static final HandConstraint RESPOND_8_16 = highCardPoints(8, 16);
    public static final HandConstraint RESPOND_8_13 = highCardPoints(8, 13);
    public static final HandConstraint RESPOND_0_7 = highCardPoints(0, 7);
    public static final HandConstraint RESPOND_17_34 = highCardPoints(17, 34);

    public static PositionCalls twoClubs(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._3H, shape(Suit.Hearts, 4, 13), RESPOND_8_13, setTrumpColor(Suit.Hearts), note("block"), ruleShow(1), id("RespondTwoClubsBid1.twoClubs _3H")),
                shows(Bid._3S, shape(Suit.Spades, 4, 13), RESPOND_8_13, setTrumpColor(Suit.Spades), note("block"), ruleShow(1), id("RespondTwoClubsBid1.twoClubs _3S")),

                shows(Bid._3D, shape(Suit.Spades, 4, 13), RESPOND_14_16, setTrumpColor(Suit.Spades), note("invit with 4 spades"), ruleShow(1), id("RespondTwoClubsBid1.twoClubs _3S")),
                shows(Bid._3C, shape(Suit.Hearts, 4, 13), RESPOND_14_16, setTrumpColor(Suit.Hearts), note("invit with 4 hearts"),  ruleShow(1), id("RespondTwoClubsBid1.twoClubs _3H")),

                shows(Bid._2NT, RESPOND_17_34, note("forcing"), ruleShow(1), id("RespondTwoClubsBid1.twoClubs _2NT")),

                shows(Bid._2H, shape(Suit.Hearts, 4, 13), RESPOND_0_7, setTrumpColor(Suit.Hearts), note("to game"), ruleShow(1), id("RespondTwoClubsBid1.twoClubs _2H")),
                shows(Bid._2S, shape(Suit.Spades, 4, 13), RESPOND_0_7, setTrumpColor(Suit.Spades), note("to game"), ruleShow(1), id("RespondTwoClubsBid1.twoClubs _2S")),

                shows(Bid._2D, RESPOND_8_16, note("ask"), ruleShow(1), id("RespondTwoClubsBid1.twoClubs _2D")),

                shows(Call.PASS, shape(Suit.Clubs, 7, 13), RESPOND_0_7, note("long clubs"), ruleShow(1), id("RespondTwoClubsBid1.twoClubs _2D")),

                properties(new Call[]{Bid._3D}, OpenTwoClubs2::twoClubs_3D, true),
                properties(new Call[]{Bid._3C}, OpenTwoClubs2::twoClubs_3C, true),
                properties(new Call[]{Bid._2NT}, OpenTwoClubs2::twoClubs_2NT, true),
                properties(new Call[]{Bid._2D}, OpenTwoClubs2::twoClubs_2D, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
