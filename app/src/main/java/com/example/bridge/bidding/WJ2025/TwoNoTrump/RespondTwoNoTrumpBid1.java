package com.example.bridge.bidding.WJ2025.TwoNoTrump;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondTwoNoTrumpBid1 extends WJ2025 {
    public static final HandConstraint RESPOND_18_34 = highCardPoints(18, 34);
    public static final HandConstraint RESPOND_15_34 = highCardPoints(15, 34);
    public static final HandConstraint RESPOND_0_14 = highCardPoints(0, 14);

    public static PositionCalls twoNoTrump(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S, shape(Suit.Clubs, 3, 13), RESPOND_15_34, note("artificial invite"), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _3S")),
                shows(Bid._3S, shape(Suit.Diamonds, 3, 13), RESPOND_15_34, note("artificial invite"), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _3S")),

                shows(Bid._3H, shape(Suit.Clubs, 0, 2), shape(Suit.Diamonds, 0, 2), RESPOND_18_34, note("artificial asking for shortness"), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _3H")),

                shows(Bid._3D, shape(Suit.Clubs.Diamonds, 3, 13), RESPOND_0_14, note("to game"), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _3D")),
                shows(Bid._3C, shape(Suit.Clubs.Clubs, 3, 13), RESPOND_0_14, note("to game"), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _3C")),

                shows(Bid._3C, betterThan(Suit.Clubs, Suit.Diamonds), id("RespondTwoNoTrumpBid1.twoNoTrump _3C")),
                shows(Bid._3D, betterThan(Suit.Diamonds, Suit.Clubs), id("RespondTwoNoTrumpBid1.twoNoTrump _3S")),

                properties(new Call[]{Bid._3H}, OpenTwoNoTrumpBid2::twoNoTrump_3H, true),
                properties(new Call[]{Bid._3S}, OpenTwoNoTrumpBid2::twoNoTrump_3S, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
