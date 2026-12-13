package com.example.bridge.bidding.WJ2025.TwoNoTrump;

import com.example.bridge.bidding.Conventions.BlackwoodWJ2025;
import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.TwoHears.RespondTwoHeartsBid2;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class OpenTwoNoTrumpBid2 extends WJ2025 {


    public static PositionCalls twoNoTrump_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4S, shape(Suit.Spades, 0,0), note("renons"), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _4S")),
                shows(Bid._4H, shape(Suit.Hearts, 0,0), note("renons"), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _4H")),
                shows(Bid._4C, shape(Suit.Clubs, 6,6), shape6511(Suit.Clubs),  ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _4C")),
                shows(Bid._4D, shape(Suit.Diamonds, 6,6), shape6511(Suit.Diamonds),  ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _4D")),


                properties(new Call[]{Bid._4S}, RespondTwoNoTrumpBid2::twoNoTrump_3H_4S, true),
                properties(new Call[]{Bid._4H}, RespondTwoNoTrumpBid2::twoNoTrump_3H_4H, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
