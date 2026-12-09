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
                shows(Bid._4D, OPEN_9_11, shape(Suit.Diamonds, 0, 1), note("(splinter)"), ruleShow(1), id("OpenTwoClubs2.twoClubs_2NT _4D")),
                shows(Bid._4C, OPEN_9_11, shape(Suit.Clubs, 0, 1), note("(splinter)"), ruleShow(1), id("OpenTwoClubs2.twoClubs_2NT _4C")),

                shows(Bid._3NT, OPEN_6_8, shape(Suit.Hearts, 4, 4), shape(Suit.Spades, 4, 4), ruleShow(1), id("OpenTwoClubs2.twoClubs_2NT _3NT")), //nigdy nie zajdzie

                shows(Bid._3S, OPEN_6_8, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 5, 13), note("weak, 5-5"), ruleShow(1), id("OpenTwoClubs2.twoClubs_2NT _3H")),
                shows(Bid._3H, OPEN_6_8, betterThan(Suit.Spades, Suit.Hearts), shape(Suit.Spades, 5, 13), note("weak, better spides"), ruleShow(1), id("OpenTwoClubs2.twoClubs_2NT _3H")),
                shows(Bid._3D, OPEN_6_8, betterThan(Suit.Hearts, Suit.Spades), shape(Suit.Hearts, 5, 13), note("weak, better hearts"), ruleShow(1), id("OpenTwoClubs2.twoClubs_2NT _3C")),
                shows(Bid._3C, OPEN_9_11, ruleShow(1), id("OpenTwoClubs2.twoClubs_2NT _3C")),

                //properties(new Call[]{Bid._3NT}, RespondTwoClubsBid2::twoClubs_2NT_3NT, true), //nigdy nie zajdzie
                properties(new Call[]{Bid._3S}, RespondTwoClubsBid2::twoClubs_2NT_3S, true),
                properties(new Call[]{Bid._4C, Bid._4D}, RespondTwoClubsBid2::twoClubs_2NT_4C4D, true),
                properties(new Call[]{Bid._3C}, RespondTwoClubsBid2::twoClubs_2NT_3C, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls twoClubs_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._2S, betterThan(Suit.Spades, Suit.Hearts), shape(Suit.Spades, 5, 13), ruleShow(1), id("OpenTwoClubs2.twoClubs_2D _2S")),
                shows(Bid._2H, betterThan(Suit.Hearts, Suit.Spades), shape(Suit.Hearts, 5, 13), ruleShow(1), id("OpenTwoClubs2.twoClubs_2D _2H")),
                //properties(new Call[]{Bid._2S}, RespondTwoClubsBid2::twoClubs_2D_2S, false), nie trzeba to juz comBids robi
                // properties(new Call[]{Bid._2H}, RespondTwoClubsBid2::twoClubs_2D_2H, false), nie trzeba to juz comBids robi

                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
