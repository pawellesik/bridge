package com.example.bridge.bidding.Constraints;

import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.Card;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.HandSummary;
import com.example.bridge.bidding.Tools.IDescribeConstraint;
import com.example.bridge.bidding.Tools.IShowsHand;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Rank;
import com.example.bridge.bidding.Tools.Suit;

import java.util.*;

/**
 * Constraint sprawdzający liczbę króli na ręce.
 * Używany analogicznie do klasy Aces, często w końcowych fazach licytacji szlemowej.
 * Obsługuje opcjonalne wykluczenie wybranego koloru (np. atutowego, którego król był już liczony jako Key Card).
 */
public class Kings extends HandConstraint implements IShowsHand, IDescribeConstraint {
    private final Set<Integer> count = new HashSet<>();
    private final Suit excludeSuit; // Kolor do pominięcia przy zliczaniu króli

    /**
     * @param count Dopuszczalne liczby króli (np. 0, 1, 2).
     */
    public Kings(int... count) {
        this(null, count);
    }

    /**
     * @param excludeSuit Kolor, którego król ma zostać pominięty (np. kolor atutowy).
     * @param count Dopuszczalne liczby króli.
     */
    public Kings(Suit excludeSuit, int... count) {
        this.excludeSuit = excludeSuit;
        for (int c : count) {
            this.count.add(c);
        }
    }

    public Suit getExcludeSuit() {
        return excludeSuit;
    }

    @Override
    public boolean conforms(Call call, PositionState ps, HandSummary hs) {
        if (excludeSuit != null && ps != null && ps.getHand() != null) {
            int kCount = 0;
            for (Suit s : Suit.values()) {
                if (s != excludeSuit && ps.getHand().contains(new Card(Rank.King, s))) {
                    kCount++;
                }
            }
            return count.contains(kCount);
        }

        Set<Integer> countKings = hs != null ? hs.getCountKings() : null;
        if (countKings == null) return true;
        for (int c : count) {
            if (countKings.contains(c)) return true;
        }
        return false;
    }

    @Override
    public void showHand(Call call, PositionState ps, HandSummary.ShowState showHand) {
        showHand.showCountKings(count);
    }

    @Override
    public String describe(Call call, PositionState ps) {
        if (count.isEmpty()) {
            return excludeSuit != null ? "Kings (excl. " + excludeSuit.toSymbol() + "): 0-3" : "Kings: 0-4";
        }
        int min = count.stream().min(Integer::compare).orElse(0);
        int max = count.stream().max(Integer::compare).orElse(4);
        String val = (min == max) ? String.valueOf(min) : min + "-" + max;
        if (excludeSuit != null) {
            return "Kings (excl. " + excludeSuit.toSymbol() + "): " + val;
        }
        return "Kings: " + val;
    }
}
