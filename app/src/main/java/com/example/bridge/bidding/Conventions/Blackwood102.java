package com.example.bridge.bidding.Conventions;

import com.example.bridge.bidding.Constraints.Shape;
import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Bidder;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.CallFeature;
import com.example.bridge.bidding.Tools.Card;
import com.example.bridge.bidding.Tools.HandSummary;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Range;
import com.example.bridge.bidding.Tools.Rank;
import com.example.bridge.bidding.Tools.Suit;

import java.util.ArrayList;
import java.util.List;

public class Blackwood102 extends Bidder {
    private static final Range PAIR_32_40 = new Range(32, 100);
    private static final Range PAIR_36_40 = new Range(36, 100);
    public static final Range OPEN_15_17 = new Range(15, 17);

    public static Iterable<CallFeature> initiateConvention(PositionState ps) {
        List<CallFeature> bids = new ArrayList<>();
        Suit trumpOrColorOrTransfer = getTrumpOrColorOrTransfer(ps);
        boolean multiColorWithoutSetTrump = isMultiColorWithoutSetTrump(ps);

        if (trumpOrColorOrTransfer != null && !multiColorWithoutSetTrump) {

            bids.add(shows(Bid._4NT, pairPoints(trumpOrColorOrTransfer, PAIR_32_40.getMin(), PAIR_32_40.getMax()), setTrumpColor(trumpOrColorOrTransfer), ruleShow(1), ruleDescription("Blackwood 102"), id("BlackwoodWJ2025.initiateConvention _4NT 1")));

            bids.add(shows(Bid._4NT, highCardPoints(OPEN_15_17), fit(2, Suit.Hearts, false), partner(new Shape.HasMinShape(Suit.Hearts, 6)), setTrumpColor(trumpOrColorOrTransfer), ruleShow(1), ruleDescription("Blackwood 102"), id("BlackwoodWJ2025.initiateConvention _4NT 2")));
            bids.add(shows(Bid._4NT, highCardPoints(OPEN_15_17), fit(2, Suit.Spades, false), partner(new Shape.HasMinShape(Suit.Spades, 6)), setTrumpColor(trumpOrColorOrTransfer), ruleShow(1), ruleDescription("Blackwood 102"), id("BlackwoodWJ2025.initiateConvention _4NT 3")));
            bids.add(shows(Bid._4NT, highCardPoints(OPEN_15_17), fit(2, Suit.Clubs, false), partner(new Shape.HasMinShape(Suit.Clubs, 6)), setTrumpColor(trumpOrColorOrTransfer), ruleShow(1), ruleDescription("Blackwood 102"), id("BlackwoodWJ2025.initiateConvention _4NT 4")));

            bids.add(properties(Bid._4NT, Blackwood102::respondKeyCards, true, "Blackwood 102"));

        } else if (trumpOrColorOrTransfer != null) {
            bids.add(shows(Bid._4NT, pairPoints(trumpOrColorOrTransfer, PAIR_32_40.getMin(), PAIR_32_40.getMax()), ruleShow(1), ruleDescription("Blackwood 102"), id("BlackwoodWJ2025.initiateConvention _4NT 5")));
            bids.add(properties(Bid._4NT, Blackwood102::respondKeyCardsMulticolor, true, "Blackwood"));

        } else {
            bids.add(shows(Bid._4NT, pairHighCardPoints(PAIR_32_40.getMin(), PAIR_32_40.getMax()), ruleShow(1), ruleDescription("Blackwood 102"), id("BlackwoodWJ2025.initiateConvention _4NT 6")));
            bids.add(properties(Bid._4NT, Blackwood102::respondKeyCardsNT, true, "Blackwood"));
        }
        return bids;
    }

    public static PositionCalls respondKeyCards(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        Suit trumpSuit = ps.getPairState().getTrumpSuit();

        if (trumpSuit != null) {
            choices.addRules(
                    shows(Bid._5C, keyCards(trumpSuit, 1, 4), ruleShow(1), ruleDescription("Blackwood: 1 or 4 Key Cards")),
                    shows(Bid._5D, keyCards(trumpSuit, 0, 3), ruleShow(1), ruleDescription("Blackwood: 0 or 3 Key Cards")),
                    shows(Bid._5H, keyCards(trumpSuit, false, 2, 5), ruleShow(1), ruleDescription("Blackwood: 2 or 5 Key Cards (without Queen)")),
                    shows(Bid._5S, keyCards(trumpSuit, true, 2, 5), kings(trumpSuit, 0), ruleShow(1), ruleDescription("Blackwood: 2 or 5 Key Cards with Queen and 0 Kings")),
                    shows(Bid._5NT, keyCards(trumpSuit, true, 2, 5), kings(trumpSuit, 1), ruleShow(1), ruleDescription("Blackwood: 2 or 5 Key Cards with Queen and 1 King")),
                    shows(Bid._6C, keyCards(trumpSuit, true, 2, 5), kings(trumpSuit, 2), ruleShow(1), ruleDescription("Blackwood: 2 or 5 Key Cards with Queen and 2 Kings")),
                    shows(Bid._6D, keyCards(trumpSuit, true, 2, 5), kings(trumpSuit, 3), ruleShow(1), ruleDescription("Blackwood: 2 or 5 Key Cards with Queen and 3 Kings")),
                    properties(new Call[]{Bid._5C, Bid._5D, Bid._5H, Bid._5S, Bid._5NT, Bid._6C, Bid._6D}, Blackwood102::placeContract, true)
            );
        }
        return choices;
    }

    public static PositionCalls respondKeyCardsMulticolor(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._5C, aces(0, 4), ruleShow(1), ruleDescription("Blackwood: 0 or 4 Aces")),
                shows(Bid._5D, aces(1), ruleShow(1), ruleDescription("Blackwood: 1 Ace")),
                shows(Bid._5H, aces(2), ruleShow(1), ruleDescription("Blackwood: 2 Aces")),
                shows(Bid._5S, aces(3), ruleShow(1), ruleDescription("Blackwood: 3 Aces")),
                properties(new Call[]{Bid._5C, Bid._5D, Bid._5H, Bid._5S}, Blackwood102::placeContractMulticolor, true)
        );
        return choices;
    }

    public static PositionCalls respondKeyCardsNT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._5C, aces(0, 4), ruleShow(1), ruleDescription("Blackwood: 0 or 4 Aces")),
                shows(Bid._5D, aces(1), ruleShow(1), ruleDescription("Blackwood: 1 Ace")),
                shows(Bid._5H, aces(2), ruleShow(1), ruleDescription("Blackwood: 2 Aces")),
                shows(Bid._5S, aces(3), ruleShow(1), ruleDescription("Blackwood: 3 Aces")),
                properties(new Call[]{Bid._5C, Bid._5D, Bid._5H, Bid._5S}, Blackwood102::placeContractNT, true)
        );
        return choices;
    }

    public static PositionCalls placeContract(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        Call partnerCall = ps.getPartner().getLastCall();
        Suit realFitSuit = findAnyFitSuit(ps);
        boolean ihaveTrumpQeen = ps.getHand() != null && realFitSuit != null && ps.getHand().contains(new Card(Rank.Queen, realFitSuit));
        Boolean partnerHasQueen = null;
        if (ps.getPartner() != null && realFitSuit != null) {
            HandSummary partnerPublicHs = ps.getPartner().getPublicHandSummary();
            HandSummary.SuitSummary suitSummary = partnerPublicHs.getSuits().get(realFitSuit);
            if (suitSummary != null) {
                partnerHasQueen = suitSummary.getHaveQueen();
            }
        }
        if (realFitSuit != null) {
            Bid bid = getNextBidWithoutTrump(partnerCall, realFitSuit);
            Bid nextCall = getNextBidWithoutTrump(bid, realFitSuit);
            if (Boolean.TRUE.equals(partnerHasQueen)) {
                choices.addRules(
                        shows(new Bid(7, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_36_40), pairKeyCards(realFitSuit, true, 5), pairKings(4), id("Blackwood102.placeContract partnerHasQueen 1")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_32_40), pairKeyCards(realFitSuit, true, 5), pairKings(3, 4), id("Blackwood102.placeContract partnerHasQueen 2")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_32_40), pairKeyCards(realFitSuit, true, 4), id("Blackwood102.placeContract partnerHasQueen 3")),
                        shows(new Bid(5, realFitSuit), setTrumpColor(realFitSuit), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract partnerHasQueen 4")),
                        shows(new Bid(5, realFitSuit), setTrumpColor(realFitSuit), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract partnerHasQueen 4")),

                        shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN, pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract partnerHasQueen 7")),
                        shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN, pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract partnerHasQueen 7")),

                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partnerBidLevel(6), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract partnerHasQueen 6")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partnerBidLevel(6), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract partnerHasQueen 6")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), IS_NON_JUMP, pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract partnerHasQueen 6")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), IS_NON_JUMP, pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract partnerHasQueen 6")),

                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partner(isLastBid(Bid._5NT)), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract partnerHasQueen 61")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partner(isLastBid(Bid._5NT)), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract partnerHasQueen 61")),

                        shows(bid, pairKeyCards(realFitSuit, true, 4, 5), pairPoints(PAIR_36_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings partnerHasQueen"), id("Blackwood102.placeContract partnerHasQueen 9")),
                        shows(bid, pairKeyCards(realFitSuit, true, 5), pairPoints(PAIR_32_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings partnerHasQueen"), id("Blackwood102.placeContract partnerHasQueen 10")),
                        properties(bid, Blackwood102::respondKings, true)
                );
            } else if (ihaveTrumpQeen) {
                choices.addRules(
                        shows(new Bid(7, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_36_40), pairKeyCards(realFitSuit, true, 5), pairKings(4), id("Blackwood102.placeContract ihaveTrumpQeen 1")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_32_40), pairKeyCards(realFitSuit, true, 5), pairKings(3, 4), id("Blackwood102.placeContract ihaveTrumpQeen 2")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_32_40), pairKeyCards(realFitSuit, true, 4), id("Blackwood102.placeContract ihaveTrumpQeen 3")),
                        shows(new Bid(5, realFitSuit), setTrumpColor(realFitSuit), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract ihaveTrumpQeen 4")),
                        shows(new Bid(5, realFitSuit), setTrumpColor(realFitSuit), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract ihaveTrumpQeen 4")),

                        shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN, pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract ihaveTrumpQeen 7")),
                        shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN, pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract ihaveTrumpQeen 7")),

                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partnerBidLevel(6), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract ihaveTrumpQeen 6")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partnerBidLevel(6), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract ihaveTrumpQeen 6")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), IS_NON_JUMP, pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract ihaveTrumpQeen 6")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), IS_NON_JUMP, pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract ihaveTrumpQeen 6")),

                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partner(isLastBid(Bid._5NT)), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract ihaveTrumpQeen 61")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partner(isLastBid(Bid._5NT)), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract ihaveTrumpQeen 61")),

                        shows(nextCall, pairKeyCards(realFitSuit, true, 4, 5), pairPoints(PAIR_36_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings ihaveTrumpQeen"), id("Blackwood102.placeContract ihaveTrumpQeen 9")),
                        shows(nextCall, pairKeyCards(realFitSuit, true, 5), pairPoints(PAIR_32_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings ihaveTrumpQeen"), id("Blackwood102.placeContract ihaveTrumpQeen 10")),
                        properties(nextCall, Blackwood102::respondKings, true)
                );
            } else if (!ihaveTrumpQeen && Boolean.FALSE.equals(partnerHasQueen)) {
                choices.addRules(
                        shows(new Bid(7, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_36_40), pairKeyCards(realFitSuit, false, 5), pairKings(4), id("Blackwood102.placeContract !ihaveTrumpQeen && 1")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_32_40), pairKeyCards(realFitSuit, false, 5), pairKings(3, 4), id("Blackwood102.placeContract !ihaveTrumpQeen && 2")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_32_40), pairKeyCards(realFitSuit, false, 4), id("Blackwood102.placeContract !ihaveTrumpQeen && 3")),
                        shows(new Bid(5, realFitSuit), setTrumpColor(realFitSuit), pairKeyCards(realFitSuit, false, 0, 1, 2, 3), id("Blackwood102.placeContract !ihaveTrumpQeen && 4")),
                        shows(new Bid(5, realFitSuit), setTrumpColor(realFitSuit), pairKeyCards(realFitSuit, false, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract !ihaveTrumpQeen && 4")),

                        shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN, pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract !ihaveTrumpQeen && 7")),
                        shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN, pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract !ihaveTrumpQeen && 7")),

                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partnerBidLevel(6), pairKeyCards(realFitSuit, false, 0, 1, 2, 3), id("Blackwood102.placeContract !ihaveTrumpQeen && 6")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partnerBidLevel(6), pairKeyCards(realFitSuit, false, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract !ihaveTrumpQeen && 6")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), IS_NON_JUMP, pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract !ihaveTrumpQeen 6")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), IS_NON_JUMP, pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract !ihaveTrumpQeen 6")),

                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partner(isLastBid(Bid._5NT)), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract !ihaveTrumpQeen 61")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partner(isLastBid(Bid._5NT)), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract !ihaveTrumpQeen 61")),

                        shows(nextCall, pairKeyCards(realFitSuit, false, 4, 5), pairPoints(PAIR_36_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings !ihaveTrumpQeen && Boolean.FALSE.equals(partnerHasQueen"), id("Blackwood102.placeContract !ihaveTrumpQeen && 9")),
                        shows(nextCall, pairKeyCards(realFitSuit, false, 5), pairPoints(PAIR_32_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings !ihaveTrumpQeen && Boolean.FALSE.equals(partnerHasQueen"), id("Blackwood102.placeContract !ihaveTrumpQeen && 10")),
                        properties(nextCall, Blackwood102::respondKings, true)
                );
            } else {
                choices.addRules(
                        shows(new Bid(7, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_36_40), pairKeyCards(realFitSuit, null, 5), pairKings(4), id("Blackwood102.placeContract 1")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_32_40), pairKeyCards(realFitSuit, null, 5), pairKings(3, 4), id("Blackwood102.placeContract 2")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_32_40), pairKeyCards(realFitSuit, null, 4), id("Blackwood102.placeContract 3")),
                        shows(new Bid(5, realFitSuit), setTrumpColor(realFitSuit), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract 4")),
                        shows(new Bid(5, realFitSuit), setTrumpColor(realFitSuit), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract 4")),

                        shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN, pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract 71")),
                        shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN, pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract 72")),

                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partnerBidLevel(6), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract 6")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partnerBidLevel(6), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract 6")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), IS_NON_JUMP, pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract 6")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), IS_NON_JUMP, pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract 6")),

                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partner(isLastBid(Bid._5NT)), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract 61")),
                        shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partner(isLastBid(Bid._5NT)), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract 61")),

                        shows(bid, pairKeyCards(realFitSuit, null, 4, 5), pairPoints(PAIR_36_40), ruleShow(1), ruleDescription("Blackwood: Ask for Queens"), id("Blackwood102.placeContract 9")),
                        shows(bid, pairKeyCards(realFitSuit, null, 5), pairPoints(PAIR_32_40), ruleShow(1), ruleDescription("Blackwood: Ask for Queens"), id("Blackwood102.placeContract 10")),
                        properties(bid, Blackwood102::respondQueens, true)
                );
            }
        } else {
            Bid bid = getNextBidWithoutTrump(partnerCall, realFitSuit);
            Bid nextCall = getNextBidWithoutTrump(bid, realFitSuit);
            choices.addRules(
                    shows(Bid._6NT, pairPoints(PAIR_32_40), pairAces(3), id("Blackwood102.placeContract 6NT")),
                    shows(Bid._5NT, pairAces(2), id("Blackwood102.placeContract 5NT")),
                    shows(Bid._6NT, partnerBidLevel(6), id("Blackwood102.placeContract 6NT")),
                    shows(nextCall, pairAces(4), pairPoints(PAIR_36_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings")),

                    properties(nextCall, Blackwood102::respondKings, true)
            );
        }
        return choices;
    }

    public static PositionCalls placeContractNoQueen(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        Call partnerCall = ps.getPartner().getLastCall();
        Suit realFitSuit = findAnyFitSuit(ps);
        if (realFitSuit != null) {
            Bid bid = getNextBidWithoutTrump(partnerCall, realFitSuit);
            choices.addRules(
                    shows(new Bid(7, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_36_40), pairKeyCards(realFitSuit, null, 5), pairKings(4), id("Blackwood102.placeContract placeContractNoQueen 1")),
                    shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_32_40), pairKeyCards(realFitSuit, null, 5), pairKings(3, 4), id("Blackwood102.placeContract placeContractNoQueen 2")),
                    shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), pairPoints(PAIR_32_40), pairKeyCards(realFitSuit, null, 4), id("Blackwood102.placeContract placeContractNoQueen 3")),
                    shows(new Bid(5, realFitSuit), setTrumpColor(realFitSuit), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract placeContractNoQueen 4")),
                    shows(new Bid(5, realFitSuit), setTrumpColor(realFitSuit), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract placeContractNoQueen 4")),

                    shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN, pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract placeContractNoQueen 7")),
                    shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN, pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract placeContractNoQueen 7")),

                    shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partnerBidLevel(6), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract placeContractNoQueen 6")),
                    shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partnerBidLevel(6), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract placeContractNoQueen 6")),
                    shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), IS_NON_JUMP, pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContractNoQueen 6")),
                    shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), IS_NON_JUMP, pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContractNoQueen 6")),

                    shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partner(isLastBid(Bid._5NT)), pairKeyCards(realFitSuit, null, 0, 1, 2, 3), id("Blackwood102.placeContract placeContractNoQueen 61")),
                    shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), partner(isLastBid(Bid._5NT)), pairKeyCards(realFitSuit, null, 4, 5), pairKings(0, 1, 2), id("Blackwood102.placeContract placeContractNoQueen 61")),

                    shows(bid, pairKeyCards(realFitSuit, null, 4, 5), pairPoints(PAIR_36_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings"), id("Blackwood102.placeContract placeContractNoQueen 9")),
                    shows(bid, pairKeyCards(realFitSuit, null, 5), pairPoints(PAIR_32_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings"), id("Blackwood102.placeContract placeContractNoQueen 10")),
                    properties(bid, Blackwood102::respondKings, true)
            );
        }
        return choices;
    }

    public static PositionCalls placeContractMulticolor(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        Suit realFitSuit = findAnyFitSuit(ps);

        if (realFitSuit != null) {
            choices.addRules(
                    shows(Bid._5NT, pairAces(4), pairPoints(PAIR_32_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings")),
                    shows(new Bid(6, realFitSuit), setTrumpColor(realFitSuit), IS_NON_JUMP, pairAces(0, 1, 2, 3)),
                    shows(new Bid(5, realFitSuit), setTrumpColor(realFitSuit), pairAces(0, 1, 2, 3)),
                    shows(Call.PASS, currentContractSuit(realFitSuit), pairAces(0, 1, 2, 3)),
                    properties(Bid._5NT, Blackwood102::respondKings, true)
            );
        } else {
            choices.addRules(
                    shows(Bid._5NT, pairAces(4), pairPoints(PAIR_36_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings")),
                    shows(Bid._6NT, pairPoints(PAIR_32_40), pairAces(3)),
                    shows(Bid._5NT, pairAces(2)),
                    shows(Bid._6NT, IS_NON_JUMP),
                    properties(Bid._5NT, Blackwood102::respondKings, true)
            );
        }
        return choices;
    }

    public static PositionCalls placeContractNT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._5NT, pairAces(4), pairPoints(PAIR_36_40), ruleShow(1), ruleDescription("Blackwood: Ask for Kings")),
                shows(Bid._7NT, pairPoints(PAIR_36_40), pairAces(4)),
                shows(Bid._6NT, pairPoints(PAIR_32_40), pairAces(3,4)),
                shows(Bid._5NT, pairAces(0,1,2,3)),
                shows(Bid._6NT, IS_NON_JUMP)
                //properties(Bid._5NT, Blackwood102::respondKings, true)
        );

        return choices;
    }

    public static PositionCalls respondKings(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        Suit trumpSuit = ps.getPairState().getTrumpSuit();
        Call partnerCall = ps.getPartner().getLastCall();

        Call call0Kings = Call.getNextCall(partnerCall);
        Call call1Kings = Call.getNextCall(call0Kings);
        Call call2Kings = Call.getNextCall(call1Kings);
        Call call3Kings = Call.getNextCall(call2Kings);

        if (trumpSuit != null) {
            choices.addRules(
                    shows(call0Kings, kings(trumpSuit, 0), ruleShow(1), ruleDescription("Blackwood: 0 Kings")),
                    shows(call1Kings, kings(trumpSuit, 1), ruleShow(1), ruleDescription("Blackwood: 1 King")),
                    shows(call2Kings, kings(trumpSuit, 2), ruleShow(1), ruleDescription("Blackwood: 2 Kings")),
                    shows(call3Kings, kings(trumpSuit, 3), ruleShow(1), ruleDescription("Blackwood: 3 Kings")),
                    properties(new Call[]{call0Kings, call1Kings, call2Kings, call3Kings}, Blackwood102::tryGrandSlam, true)
            );
        } else {
            choices.addRules(
                    shows(call0Kings, kings(0), ruleShow(1), ruleDescription("Blackwood: 0 Kings")),
                    shows(call1Kings, kings(1), ruleShow(1), ruleDescription("Blackwood: 1 King")),
                    shows(call2Kings, kings(2), ruleShow(1), ruleDescription("Blackwood: 2 Kings")),
                    shows(call3Kings, kings(3), ruleShow(1), ruleDescription("Blackwood: 3 Kings")),
                    properties(new Call[]{call0Kings, call1Kings, call2Kings, call3Kings}, Blackwood102::tryGrandSlam, true)
            );

        }
        return choices;
    }

    public static PositionCalls respondQueens(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        Suit trumpSuit = ps.getPairState().getTrumpSuit();
        Call partnerCall = ps.getPartner().getLastCall();

        Call callNoQueen = Call.getNextCall(partnerCall);
        Call callQueen0Kings = Call.getNextCall(callNoQueen);
        Call callQueen1Kings = Call.getNextCall(callQueen0Kings);
        Call callQueen2Kings = Call.getNextCall(callQueen1Kings);
        Call callQueen3Kings = Call.getNextCall(callQueen2Kings);

        if (trumpSuit != null) {
            choices.addRules(
                    shows(callNoQueen, hasTrumpQueen(false), ruleShow(1), ruleDescription("Blackwood: without Queen")),
                    shows(callQueen0Kings, hasTrumpQueen(), kings(trumpSuit, 0), ruleShow(1), ruleDescription("Blackwood: with Queen, 0 King")),
                    shows(callQueen1Kings, hasTrumpQueen(), kings(trumpSuit, 1), ruleShow(1), ruleDescription("Blackwood: with Queen, 1 King")),
                    shows(callQueen2Kings, hasTrumpQueen(), kings(trumpSuit, 2), ruleShow(1), ruleDescription("Blackwood: with Queen, 2 Kings")),
                    shows(callQueen3Kings, hasTrumpQueen(), kings(trumpSuit, 3), ruleShow(1), ruleDescription("Blackwood: with Queen, 3 Kings")),
                    properties(new Call[]{callNoQueen}, Blackwood102::placeContractNoQueen, true),
                    properties(new Call[]{callQueen0Kings, callQueen1Kings, callQueen2Kings, callQueen3Kings}, Blackwood102::tryGrandSlam, true)
            );
        }
        return choices;
    }


    public static PositionCalls tryGrandSlam(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        Suit realFitSuit = findAnyFitSuit(ps);
        boolean multiColorWithoutSetTrump = isMultiColorWithoutSetTrump(ps);
        if (realFitSuit != null && !multiColorWithoutSetTrump) {
            choices.addRules(
                    shows(new Bid(7, realFitSuit), pairKeyCards(realFitSuit, true, 5), pairKings(4)),
                    shows(new Bid(7, realFitSuit), fit(9), pairKeyCards(realFitSuit, false, 5), pairKings(4)),
                    shows(Call.PASS, CONTRACT_IS_AGREED_STRAIN),
                    shows(new Bid(6, realFitSuit)),
                    shows(new Bid(7, realFitSuit), IS_NON_JUMP)
            );
        } else if (multiColorWithoutSetTrump) {
            choices.addRules(
                    shows(new Bid(7, realFitSuit), pairAces(4), pairKings(4)),
                    shows(Call.PASS, currentContractSuit(realFitSuit)),
                    shows(new Bid(6, realFitSuit)),
                    shows(new Bid(7, realFitSuit), IS_NON_JUMP)
            );
        } else {
            choices.addRules(
                    shows(Bid._7NT, pairAces(4), pairKings(4)),
                    shows(Bid._6NT),
                    shows(Bid._7NT, IS_NON_JUMP)
            );
        }
        return choices;
    }

    private static boolean isMultiColorWithoutSetTrump(PositionState ps) {
        if (ps.getPairState().getTrumpSuit() != null) return false;
        HandSummary hs2 = ps.getPartner() != null ? ps.getPartner().getPublicHandSummary() : null;
        if (hs2 != null) {
            int suitsWithMin5 = 0;
            int suitsWithExact4 = 0;

            for (Suit s : Suit.values()) {
                HandSummary.SuitSummary ss = hs2.getSuits().get(s);
                if (ss != null && ss.getShape() != null) {
                    int min = ss.getShape().getMin();
                    if (min >= 5) {
                        suitsWithMin5++;
                    } else if (min == 4) {
                        suitsWithExact4++;
                    }
                }
            }

            // 5+ i 5+ -> multi (true)
            if (suitsWithMin5 >= 2) {
                return true;
            }

            // 4+ i 4+ (dokładnie dwa kolory 4+ bez żadnego 5+) -> multi (true)
            if (suitsWithExact4 >= 2 && suitsWithMin5 == 0) {
                return true;
            }
        }
        return false;
    }


    private static Suit findAnyFitSuit(PositionState ps) {
        if (ps == null) return null;

        HandSummary hs1 = ps.getPrivateHandSummary() != null ? ps.getPrivateHandSummary() : ps.getPublicHandSummary();
        HandSummary hs2 = ps.getPartner() != null ? ps.getPartner().getPublicHandSummary() : null;

        if (hs1 == null || hs2 == null) return null;

        Suit bestSuit = null;
        int maxFit = 7;

        Suit[] preferredOrder = new Suit[]{Suit.Spades, Suit.Hearts, Suit.Clubs, Suit.Diamonds};

        for (Suit s : preferredOrder) {
            HandSummary.SuitSummary ss1 = hs1.getSuits().get(s);
            HandSummary.SuitSummary ss2 = hs2.getSuits().get(s);
            if (ss1 != null && ss2 != null) {
                Range shape1 = ss1.getShape();
                Range shape2 = ss2.getShape();
                if (shape1 != null && shape2 != null) {
                    int total = shape1.getMin() + shape2.getMin();
                    if (total > maxFit) {
                        maxFit = total;
                        bestSuit = s;
                    }
                }
            }
        }
        return bestSuit;
    }

    private static Suit getTrumpOrColorOrTransfer(PositionState ps) {
        //zwraca kolory, atu albo transfer
        if (ps == null) return null;

        Suit trump = ps.getPairState().getTrumpSuit();
        if (trump != null) return trump;

        if (ps.getPartner() != null) {
            com.example.bridge.bidding.Tools.CallDetails partnerCallDetails = ps.getPartner().getLastCallDetails();
            if (partnerCallDetails != null) {
                // A) Sprawdzamy, czy w regułach odzywki partnera występuje TransferSuit
                for (com.example.bridge.bidding.Tools.BidRule rule : partnerCallDetails.getRules()) {
                    for (com.example.bridge.bidding.Tools.Constraint c : rule.getConstraints()) {
                        if (c instanceof com.example.bridge.bidding.Constraints.TransferSuit) {
                            return ((com.example.bridge.bidding.Constraints.TransferSuit) c).getTargetSuit();
                        }
                    }
                }
            }
        }
        return ps.getPairState().getLastShownSuit();
    }

    private static Bid getNextBidWithoutTrump(Call partnerCall, Suit suit) {
        if (partnerCall != null) {
            Call nCall = Call.getNextCall(partnerCall);

            while (true) {
                if (nCall instanceof Bid) {
                    Suit suitOfNextCall = ((Bid) nCall).getSuit();
                    if (suit != suitOfNextCall) {
                        return (Bid) nCall;
                    } else {
                        nCall = Call.getNextCall(nCall);
                    }
                }
            }

        }
        return (Bid) Call.PASS;
    }
}
