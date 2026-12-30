package com.example.bridge.bidding.WJ2025.TwoClubs;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ.CompeteWJ;
import com.example.bridge.bidding.WJ.RecursionWJ;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondTwoClubsBid3 extends WJ2025 {

    public static final HandConstraint BID_14_15 = highCardPoints(14, 15);
    public static final HandConstraint BID_16_16 = highCardPoints(16, 16);

    public static PositionCalls twoClubs_3D_3H(PositionState ps) {

        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._3S, setTrumpColor(Suit.Spades), BID_14_15, ruleShow(1), id("RespondTwoClubsBid2.twoClubs_3D_3H _3S")),
                shows(Bid._4S, setTrumpColor(Suit.Spades), BID_16_16, ruleShow(1), id("RespondTwoClubsBid2.twoClubs_3D_3H _4S")),

                partnerBids(RecursionWJ::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_3D_4H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4S, setTrumpColor(Suit.Spades), ruleShow(1), id("RespondTwoClubsBid2.twoClubs_3D_4H _4S")),
                partnerBids(RecursionWJ::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_3C_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._3H, setTrumpColor(Suit.Hearts), BID_14_15, ruleShow(1), id("RespondTwoClubsBid2.twoClubs_3C_3D _3H")),
                shows(Bid._4H, setTrumpColor(Suit.Hearts), BID_16_16, ruleShow(1), id("RespondTwoClubsBid2.twoClubs_3C_3D _4H")),

                partnerBids(RecursionWJ::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_3C_4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4H, setTrumpColor(Suit.Hearts), ruleShow(1), id("RespondTwoClubsBid2.twoClubs_3C_4D _4H")),
                partnerBids(RecursionWJ::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2NT_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4C, setTrumpColor(Suit.Hearts), betterThan(Suit.Hearts, Suit.Spades), ruleShow(1), id("RespondTwoClubsBid2.twoClubs_2NT_3S _4C")),
                shows(Bid._4D, setTrumpColor(Suit.Spades), betterThan(Suit.Spades, Suit.Hearts), ruleShow(1), id("RespondTwoClubsBid2.twoClubs_2NT_3S _4D")),
                properties(new Call[]{Bid._4C}, OpenTwoClubsBid4::twoClubs_2NT_3S_4C, true),
                properties(new Call[]{Bid._4D}, OpenTwoClubsBid4::twoClubs_2NT_3S_4D, true),
                partnerBids(RecursionWJ::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2NT_4C4D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(
                shows(Bid._4NT, setTrumpColor(Suit.Hearts), betterThan(Suit.Hearts, Suit.Spades), ruleShow(1), id("RespondTwoClubsBid2.twoClubs_2NT_4C4D _4NT")),
                shows(Bid._5C, setTrumpColor(Suit.Spades), betterThan(Suit.Spades, Suit.Hearts), ruleShow(1), id("RespondTwoClubsBid2.twoClubs_2NT_4C4D _5C")),
                properties(new Call[]{Bid._4NT}, OpenTwoClubsBid4::twoClubs_2NT_4C4D_4NT, true),
                properties(new Call[]{Bid._5C}, OpenTwoClubsBid4::twoClubs_2NT_4C4D_5C, true),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2NT_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(

                shows(Bid._3D, note("Second ask"), ruleShow(1), id("RespondTwoClubsBid2.twoClubs_2NT_3C _3D")),
                properties(new Call[]{Bid._3D}, OpenTwoClubsBid4::twoClubs_2NT_3C_3D, true),
                partnerBids(RecursionWJ::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


}
