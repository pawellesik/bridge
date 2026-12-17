package com.example.bridge.bidding.WJ2025.Clubs;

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


public class OpenClubBid3 extends WJ2025 {
    public static final HandConstraint BIDDING_21_22 = highCardPoints(21, 22);
    public static final HandConstraint BIDDING_18_21 = highCardPoints(18, 21);
    public static final HandConstraint BIDDING_12_17 = highCardPoints(12, 17);
    public static final HandConstraint BIDDING_12_14 = highCardPoints(12, 14);
    public static final HandConstraint BIDDING_15_17 = highCardPoints(15, 17);

    public static PositionCalls oneClub_1D_1S_1NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, shape(Suit.Spades, 4, 13), shape(Suit.Clubs, 5, 13), BIDDING_21_22, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_1NT _3NT")),
                shows(Bid._3H, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_1NT _3H")),
                shows(Bid._3D, shape(Suit.Spades, 5, 13), shape(Suit.Diamonds, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_1NT _3D")),
                shows(Bid._3C, shape(Suit.Spades, 5, 13), shape(Suit.Clubs, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_1NT _3C")),
                shows(Bid._2NT, shape(Suit.Spades, 4, 4), shape(Suit.Clubs, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_1NT _2NT")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_1NT _2S")),
                shows(Bid._2H, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 4, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_1NT _2H")),
                shows(Bid._2D, shape(Suit.Spades, 4, 13), shape(Suit.Diamonds, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_1NT _2D")),
                shows(Bid._2C, shape(Suit.Spades, 4, 13), shape(Suit.Clubs, 5, 13), BIDDING_12_17, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_1NT _2C")),
                shows(Call.PASS, BIDDING_12_14, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_1NT _PASS")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1S_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 4, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_2C _4C")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_2C _3H")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_2C _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Spades, 4, 13), BIDDING_15_17, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_2C _3C")),
                shows(Bid._2S, shape(Suit.Spades, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_2C _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 4, 13), shape(Suit.Spades, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_2C _2H")),
                shows(Bid._2D, shape(Suit.Diamonds, 5, 13), shape(Suit.Spades, 4, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_2C _2D")),
                shows(Call.PASS, BIDDING_12_14, ruleShow(1), id("OpenClubBid3.oneClub_1D_1S_2C _PASS")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1H_1NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3NT, shape(Suit.Hearts, 4, 13), shape(Suit.Clubs, 5, 13), BIDDING_21_22, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_1NT _3NT")),
                shows(Bid._3H, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_1NT _3H")),
                shows(Bid._3D, shape(Suit.Hearts, 5, 13), shape(Suit.Diamonds, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_1NT _3D")),
                shows(Bid._3C, shape(Suit.Hearts, 5, 13), shape(Suit.Clubs, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_1NT _3C")),
                shows(Bid._2NT, shape(Suit.Hearts, 4, 4), shape(Suit.Clubs, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_1NT _2NT")),
                shows(Bid._2S, shape(Suit.Hearts, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_1NT _2S")),
                shows(Bid._2H, shape(Suit.Hearts, 5, 13), shape(Suit.Spades, 4, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_1NT _2H")),
                shows(Bid._2D, shape(Suit.Hearts, 4, 13), shape(Suit.Diamonds, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_1NT _2D")),
                shows(Bid._2C, shape(Suit.Hearts, 4, 13), shape(Suit.Clubs, 5, 13), BIDDING_12_17, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_1NT _2C")),
                shows(Call.PASS, BIDDING_12_14, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_1NT _PASS")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1H_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._4C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 4, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_2C _4C")),
                shows(Bid._3S, shape(Suit.Spades, 5, 13), shape(Suit.Hearts, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_2C _3S")),
                shows(Bid._3D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_2C _3D")),
                shows(Bid._3C, shape(Suit.Clubs, 5, 13), shape(Suit.Hearts, 4, 13), BIDDING_15_17, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_2C _3C")),
                shows(Bid._2H, shape(Suit.Hearts, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_2C _2S")),
                shows(Bid._2S, shape(Suit.Spades, 4, 13), shape(Suit.Hearts, 5, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_2C _2H")),
                shows(Bid._2D, shape(Suit.Diamonds, 5, 13), shape(Suit.Hearts, 4, 13), BIDDING_18_21, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_2C _2D")),
                shows(Call.PASS, BIDDING_12_14, ruleShow(1), id("OpenClubBid3.oneClub_1D_1H_2C _PASS")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

}
