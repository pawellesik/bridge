package com.example.bridge.bidding.WJ2025.TwoClubs;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.NoTrump.RespondNoTrump2;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class OpenTwoClubs2 extends WJ2025 {

    public static final HandConstraint OPEN_9_11 = highCardPoints(9, 11);
    public static final HandConstraint OPEN_6_8 = highCardPoints(6, 8);

    public static PositionCalls twoClubs_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3H, OPEN_6_8, setTrumpColor(Suit.Spades), note("transfer"), ruleShow(1), id("OpenTwoClubs2.twoClubs_3D _3H")),
                shows(Bid._4H, OPEN_9_11, setTrumpColor(Suit.Spades), note("transfer"), ruleShow(1), id("OpenTwoClubs2.twoClubs_3D _4H")),
                properties(new Call[]{Bid._3H}, RespondTwoClubsBid2::twoClubs_3D_3H, true),
                properties(new Call[]{Bid._4H}, RespondTwoClubsBid2::twoClubs_3D_4H, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3D, OPEN_6_8, setTrumpColor(Suit.Hearts), note("transfer"), ruleShow(1), id("OpenTwoClubs2.twoClubs_3C _3D")),
                shows(Bid._4D, OPEN_9_11, setTrumpColor(Suit.Hearts), note("transfer"), ruleShow(1), id("OpenTwoClubs2.twoClubs_3C _4D")),
                properties(new Call[]{Bid._3D}, RespondTwoClubsBid2::twoClubs_3C_3D, true),
                properties(new Call[]{Bid._4D}, RespondTwoClubsBid2::twoClubs_3C_4D, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
