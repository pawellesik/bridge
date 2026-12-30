package com.example.bridge.bidding.WJ2025.Spade;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Range;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ.CompeteWJ;
import com.example.bridge.bidding.WJ.RecursionWJ;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondSpadeBid1 extends WJ2025 {

    public static final HandConstraint BID_9_14 = highCardPoints(9, 14);
    public static final HandConstraint BID_12_16 = highCardPoints(12, 16);
    public static final HandConstraint BID_12_14 = highCardPoints(12, 14);
    public static final HandConstraint BID_10_11 = highCardPoints(10, 11);
    public static final HandConstraint BID_7_9 = highCardPoints(7, 9);
    public static final HandConstraint BID_12_40 = highCardPoints(12, 40);
    public static final HandConstraint BID_15_40 = highCardPoints(15, 40);
    public static final HandConstraint BID_7_11 = highCardPoints(7, 11);
    public static final HandConstraint BID_7_40 = highCardPoints(7, 40);

    public static final Range PAIR_GAME = new Range(27, 31);

    public static PositionCalls oneSpade(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);


        choices.addRules(
                //shows(Bid._3NT, shape(Suit.Spades, 4, 13), highCardPoints(BID_9_14), DECENT_PLUS_SUIT, ruleShow(1), id("RespondSpadeBid1.oneSpade _3NT")),
                shows(Bid._4H, shape(Suit.Spades, 4, 13), shape(Suit.Hearts, 0, 1), setTrumpColor(Suit.Spades), BID_12_16, ruleShow(1), note("Splinter"), id("RespondSpadeBid1.oneSpade _4H")),
                shows(Bid._4C, shape(Suit.Spades, 4, 13), shape(Suit.Clubs, 0, 1), setTrumpColor(Suit.Spades), BID_12_16, ruleShow(1), note("Splinter"), id("RespondSpadeBid1.oneSpade _4C")),
                shows(Bid._4D, shape(Suit.Spades, 4, 13), shape(Suit.Diamonds, 0, 1), setTrumpColor(Suit.Spades), BID_12_16, ruleShow(1), note("Splinter"), id("RespondSpadeBid1.oneSpade _4D")),

                shows(Bid._4S, BID_12_14, FIT_8_PLUS, setTrumpColor(Suit.Spades), id("RespondSpadeBid1.oneSpade _4S")),

                shows(Bid._2NT, shape(Suit.Spades, 3, 13), setTrumpColor(Suit.Spades), BID_10_11, ruleShow(1), id("RespondSpadeBid1.oneSpade _2NT")),

                shows(Bid._3H, shape(6, 13), BID_10_11, ruleShow(1), id("RespondSpadeBid1.oneSpade _3H")),
                shows(Bid._3D, shape(6, 13), BID_10_11, ruleShow(1), id("RespondSpadeBid1.oneSpade _3D")),
                shows(Bid._3C, shape(6, 13), BID_10_11, ruleShow(1), id("RespondSpadeBid1.oneSpade _3C")),

                shows(Bid._2S, fit(), setTrumpColor(Suit.Spades), BID_7_9, ruleShow(1), id("RespondSpadeBid1.oneSpade _2S")),

                shows(Bid._2H, shape(5, 13), BID_12_40, ruleShow(1), id("RespondSpadeBid1.oneSpade _2S")),

                shows(Bid._2D, shape(5, 13), BID_15_40, id("RespondSpadeBid1.oneSpade _2D")),
                shows(Bid._2C, shape(2, 13), BID_15_40, note("Forcing"), id("RespondSpadeBid1.oneSpade _2C")),

                shows(Bid._2D, shape(5, 13), BID_12_40, ruleShow(1), id("RespondSpadeBid1.oneSpade _2D")),

                shows(Bid._2C, shape(2, 13), BID_12_40, ruleShow(1), id("RespondSpadeBid1.oneSpade _2C")),

                shows(Bid._1NT, shape(Suit.Spades, 0, 2), BID_7_11, ruleShow(1), id("RespondSpadeBid1.oneSpade _1NT")),

                //properties(new Call[]{Bid._3NT}, OpenSpadeBid2::spade_3NT, false),
                properties(new Call[]{Bid._4H}, OpenSpadeBid2::spade_4H, false),
                properties(new Call[]{Bid._4C}, OpenSpadeBid2::spade_4C, false),
                properties(new Call[]{Bid._4D}, OpenSpadeBid2::spade_4D, false),
                properties(new Call[]{Bid._3H}, OpenSpadeBid2::spade_3H, false),
                properties(new Call[]{Bid._3D}, OpenSpadeBid2::spade_3D, false),
                properties(new Call[]{Bid._3C}, OpenSpadeBid2::spade_3C, false),
                properties(new Call[]{Bid._2NT}, OpenSpadeBid2::spade_2NT, false),
                properties(new Call[]{Bid._2S}, OpenSpadeBid2::spade_2S, false),
                properties(new Call[]{Bid._2H}, OpenSpadeBid2::spade_2H, false),
                properties(new Call[]{Bid._2D}, OpenSpadeBid2::spade_2D, false),
                properties(new Call[]{Bid._2C}, OpenSpadeBid2::spade_2C, false),
                properties(new Call[]{Bid._1NT}, OpenSpadeBid2::spade_1NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)

        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


}
