package com.example.bridge.bidding.Constraints;

import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.HandSummary;
import com.example.bridge.bidding.Tools.IDescribeConstraint;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;

import java.util.*;

/**
 * Constraint sprawdzający łączną liczbę Key Cards (asy + król atutowy) posiadanych przez parę.
 * Kluczowe przy ocenie szans na szlemika lub szlema w oparciu o wiedzę o obu rękach.
 */
public class PairKeyCards extends HandConstraint implements IDescribeConstraint {
    private final int[] count;      // Dopuszczalne sumy Key Cards w parze
    private final Suit trumpSuit;   // Kolor atutu
    private final Boolean hasQueen; // Informacja o damie atutowej (czy para ją posiada)

    public PairKeyCards(Suit trumpSuit, Boolean hasQueen, int... count) {
        this.trumpSuit = trumpSuit;
        this.hasQueen = hasQueen;
        this.count = count;
        this.includeInDescription = true;
    }

    @Override
    public boolean conforms(Call call, PositionState ps, HandSummary hs) {
        Set<Integer> ourKeyCards = hs.getCountAces();
        Set<Integer> partnerKeyCards = ps.getPartner().getPublicHandSummary().getCountAces();
        Boolean partnerHasQueen = null;
        Boolean weHaveQueen = null;

        if (trumpSuit != null) {
            ourKeyCards = hs.getSuits().get(trumpSuit).getKeyCards();
            weHaveQueen = hs.getSuits().get(trumpSuit).getHaveQueen();
            partnerKeyCards = ps.getPartner().getPublicHandSummary().getSuits().get(trumpSuit).getKeyCards();
            partnerHasQueen = ps.getPartner().getPublicHandSummary().getSuits().get(trumpSuit).getHaveQueen();
        }

        if (ourKeyCards == null) {
            if (partnerKeyCards == null) return true;
            return Arrays.stream(count).max().orElse(0) >= partnerKeyCards.stream().min(Integer::compare).orElse(0);
        }
        if (partnerKeyCards == null) {
            return Arrays.stream(count).max().orElse(0) >= ourKeyCards.stream().min(Integer::compare).orElse(0);
        }

        if (hasQueen != null) {
            if (!hasQueen && (Boolean.TRUE.equals(weHaveQueen) || Boolean.TRUE.equals(partnerHasQueen))) return false;
            if (hasQueen && (Boolean.FALSE.equals(weHaveQueen) && Boolean.FALSE.equals(partnerHasQueen))) return false;
        }

        int maxPossible = (trumpSuit != null) ? 5 : 4;
        for (int ourCount : ourKeyCards) {
            int validPartnerCounts = 0;
            boolean failedAnyValidCount = false;
            boolean matchedAnyValidCount = false;

            for (int pCount : partnerKeyCards) {
                int totalKeyCards = ourCount + pCount;
                if (totalKeyCards > maxPossible) continue;
                validPartnerCounts++;

                boolean matched = false;
                for (int c : count) {
                    if (c == totalKeyCards) {
                        matched = true;
                        break;
                    }
                }
                if (matched) {
                    matchedAnyValidCount = true;
                } else {
                    failedAnyValidCount = true;
                }
            }

            if (validPartnerCounts > 0) {
                // Dla pasowania (gdy zakres obejmuje niskie liczby 0..3) wymagamy pewności (brak ewentualnego przeskoku ponad limit)
                boolean isStoppingConstraint = Arrays.stream(count).max().orElse(0) <= 3;
                if (isStoppingConstraint) {
                    if (!failedAnyValidCount) return true;
                } else {
                    if (matchedAnyValidCount) return true;
                }
            }
        }
        return false;
    }

    @Override
    public String describe(Call call, PositionState ps) {
        String s = (count.length == 1 && count[0] == 1) ? "" : "s";
        String countStr = Arrays.toString(count).replace("[", "").replace("]", "").replace(",", " or");
        if (trumpSuit != null) {
            String str = countStr + " key card" + s;
            if (hasQueen != null) {
                str += hasQueen ? " and queen" : " no queen";
            }
            return str;
        } else {
            return countStr + " Ace" + s;
        }
    }
}




























































































































































































































































































































































































































































































