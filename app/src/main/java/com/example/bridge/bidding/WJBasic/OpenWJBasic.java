package com.example.bridge.bidding.WJBasic;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.CallFeature;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJBasic.Clubs.RespondClubBid1;
import com.example.bridge.bidding.WJBasic.Diamond.RespondDiamondBid1;
import com.example.bridge.bidding.WJBasic.Heart.RespondHeartBid1;
import com.example.bridge.bidding.WJBasic.NoTrump.RespondNoTrumpBid1;
import com.example.bridge.bidding.WJ.SolidSuitWJ;
import com.example.bridge.bidding.WJBasic.Spade.RespondSpadeBid1;
import com.example.bridge.bidding.WJBasic.TwoClubs.RespondTwoClubsBid1;
import com.example.bridge.bidding.WJBasic.TwoDiamods.RespondTwoDiamondsBid1;
import com.example.bridge.bidding.WJBasic.TwoHears.RespondTwoHeartsBid1;
import com.example.bridge.bidding.WJBasic.TwoNoTrump.RespondTwoNoTrumpBid1;
import com.example.bridge.bidding.WJBasic.TwoSpides.RespondTwoSpadesBid1;
import com.example.bridge.bidding.WJ2025.WJ2025;

import java.util.ArrayList;
import java.util.List;

public class OpenWJBasic extends WJ2025 {

    public static final HandConstraint BID_12_17 = highCardPoints(12, 17);
    public static final HandConstraint BID_11_17 = highCardPoints(11, 17);
    public static final HandConstraint BID_12_14 = highCardPoints(12, 14);
    public static final HandConstraint BID_11_14 = highCardPoints(11, 14);
    public static final HandConstraint BID_15_17 = highCardPoints(15, 17);
    public static final HandConstraint BID_18_40 = highCardPoints(18, 40);
    public static final HandConstraint BID_0_10 = highCardPoints(0, 10);
    public static final HandConstraint BID_6_10 = highCardPoints(6, 10);
    public static final HandConstraint BID_8_11 = highCardPoints(8, 11);

    public static PositionCalls getOpenPositionCalls(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);

        choices.addRules(SolidSuitWJ.BIDS(ps));
        choices.addRules(open1NT(ps));
        choices.addRules(openSuitWeak(ps));
        choices.addRules(openSuit(ps));

        return choices;
    }

    public static Iterable<CallFeature> openSuit(PositionState ps) {
        List<CallFeature> bids = new ArrayList<>();

        bids.add(shows(Bid._2NT, shape(Suit.Clubs, 5, 8), shape(Suit.Diamonds, 5, 8), BID_6_10, ruleShow(1), id("OpenWJ2025.openSuit _2NT")));

        bids.add(shows(Bid._2S, shape(5, 8), shape(Suit.Clubs, 5, 8), BID_6_10, ruleShow(1), id("OpenWJ2025.openSuit _2S")));
        bids.add(shows(Bid._2S, shape(5, 8), shape(Suit.Diamonds, 5, 8), BID_6_10, ruleShow(1), id("OpenWJ2025.openSuit _2S")));

        bids.add(shows(Bid._2H, shape(5, 8), shape(Suit.Clubs, 5, 8), BID_6_10, ruleShow(1), id("OpenWJ2025.openSuit _2H")));
        bids.add(shows(Bid._2H, shape(5, 8), shape(Suit.Diamonds, 5, 8), BID_6_10, ruleShow(1), id("OpenWJ2025.openSuit _2H")));

        bids.add(shows(Bid._2D, shape(Suit.Spades, 6, 13), BID_6_10, ruleShow(1), id("OpenWJ2025.openSuit _2D")));
        bids.add(shows(Bid._2D, shape(Suit.Hearts, 6, 13), BID_6_10, ruleShow(1), id("OpenWJ2025.openSuit _2D")));

        bids.add(shows(Bid._2C, shape(6, 13), BID_11_14, ruleShow(1), id("OpenWJ2025.openSuit _2C")));
        bids.add(shows(Bid._2C, shape(Suit.Spades, 4, 13), BID_11_14, ruleShow(1), id("OpenWJ2025.openSuit _2C")));
        bids.add(shows(Bid._2C, shape(Suit.Hearts, 4, 13), BID_11_14, ruleShow(1), id("OpenWJ2025.openSuit _2C")));


        if (ps.getSeat() < 3) {
            bids.add(shows(Bid._1S, shape(6, 13), BID_12_17, id("OpenWJ2025.openSuit _1S")));
            bids.add(shows(Bid._1H, shape(6, 13), BID_12_17, id("OpenWJ2025.openSuit _1H")));
            bids.add(shows(Bid._1S, shape(5, 13), BID_12_17, ruleShow(1), id("OpenWJ2025.openSuit _1S")));
            bids.add(shows(Bid._1H, shape(5, 13), BID_12_17, ruleShow(1), id("OpenWJ2025.openSuit _1H")));

            bids.add(shows(Bid._1D, shape(5, 13), BID_12_17, ruleShow(1), id("OpenWJ2025.openSuit _1D")));
            bids.add(shows(Bid._1D, shape(4, 13), shape(Suit.Clubs, 5, 13), BID_12_17, ruleShow(1), id("OpenWJ2025.openSuit _1D")));
            bids.add(shows(Bid._1D, shape4441(Suit.Clubs), BID_12_17, ruleShow(1), id("OpenWJ2025.openSuit _1D")));

            bids.add(shows(Bid._1C, BID_12_14, BALANCED, ruleShow(1), id("OpenWJ2025.openSuit _1C")));
            bids.add(shows(Bid._1C, shape(5, 13), BID_12_17, ruleShow(1), id("OpenWJ2025.openSuit _1C")));
            bids.add(shows(Bid._1C, BID_18_40, ruleShow(1)));
            bids.add(shows(Bid._1C, BID_12_17, id("OpenWJ2025.openSuit _1C")));

        } else if (ps.getSeat() >= 3) {
            bids.add(shows(Bid._1S, shape(6, 13), BID_11_17, id("OpenWJ2025.openSuit _1S")));
            bids.add(shows(Bid._1H, shape(6, 13), BID_11_17, id("OpenWJ2025.openSuit _1H")));
            bids.add(shows(Bid._1S, shape(5, 13), BID_11_17, ruleShow(1), id("OpenWJ2025.openSuit OpenAfterPass _1S")));
            bids.add(shows(Bid._1H, shape(5, 13), BID_11_17, ruleShow(1), id("OpenWJ2025.openSuit OpenAfterPass _1H")));

            bids.add(shows(Bid._1D, shape(5, 13), BID_11_17, ruleShow(1), id("OpenWJ2025.openSuit _1D")));
            bids.add(shows(Bid._1D, shape(4, 13), shape(Suit.Clubs, 5, 13), BID_11_17, ruleShow(1), id("OpenWJ2025.openSuit _1D")));
            bids.add(shows(Bid._1D, shape4441(Suit.Clubs), BID_11_17, ruleShow(1), id("OpenWJ2025.openSuit _1D")));

            bids.add(shows(Bid._1C, BID_11_14, BALANCED, ruleShow(1), id("OpenWJ2025.openSuit _1C")));
            bids.add(shows(Bid._1C, shape(5, 13), BID_11_17, ruleShow(1), id("OpenWJ2025.openSuit _1C")));
            bids.add(shows(Bid._1C, BID_18_40, ruleShow(1)));
            bids.add(shows(Bid._1C, BID_11_17, id("OpenWJ2025.openSuit _1C")));
        }

        bids.add(shows(Call.PASS, BID_0_10, id("OpenWJ2025.openSuit _PASS")));
        bids.add(partnerBids(Bid._1C, RespondClubBid1::oneClub));
        bids.add(partnerBids(Bid._1D, RespondDiamondBid1::oneDiamond));
        bids.add(partnerBids(Bid._1H, RespondHeartBid1::oneHeart));
        bids.add(partnerBids(Bid._1S, RespondSpadeBid1::oneSpade));
        bids.add(partnerBids(Bid._2C, RespondTwoClubsBid1::twoClubs));
        bids.add(partnerBids(Bid._2D, RespondTwoDiamondsBid1::twoDiamonds));
        bids.add(partnerBids(Bid._2H, RespondTwoHeartsBid1::twoHearts));
        bids.add(partnerBids(Bid._2S, RespondTwoSpadesBid1::twoSpades));
        bids.add(partnerBids(Bid._2NT, RespondTwoNoTrumpBid1::twoNoTrump));
        return bids;
    }

    private static List<CallFeature> open1NT(PositionState ps) {
        List<CallFeature> rules = new ArrayList<>();
        rules.add(shows(Bid._1NT, shape(Suit.Spades, 2, 4), shape(Suit.Hearts, 2, 4), BID_15_17, BALANCED, ruleShow(1), id("OpenWJ2025.open1NT 1NT")));
        rules.add(partnerBids(RespondNoTrumpBid1::oneNT));
        return rules;
    }

    private static List<CallFeature> openSuitWeak(PositionState ps) {
        List<CallFeature> rules = new ArrayList<>();
        rules.add(shows(Bid._3S, shape(7, 13), BID_6_10, ruleShow(1), id("OpenWJ2025.openSuitWeak _3S")));
        rules.add(shows(Bid._3H, shape(7, 13), BID_6_10, ruleShow(1), id("OpenWJ2025.openSuitWeak _3H")));
        rules.add(shows(Bid._3D, shape(7, 13), BID_6_10, ruleShow(1), id("OpenWJ2025.openSuitWeak _3D")));
        rules.add(shows(Bid._3C, shape(7, 13), BID_6_10, ruleShow(1), id("OpenWJ2025.openSuitWeak _3C")));
        return rules;
    }

}
