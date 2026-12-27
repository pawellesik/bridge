package com.example.bridge.bidding.Constraints;

import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.HandSummary;
import com.example.bridge.bidding.Tools.IDescribeConstraint;
import com.example.bridge.bidding.Tools.PositionState;

import java.util.*;

/**
 * Constraint sprawdzający łączną liczbę króli posiadanych przez parę.
 * Wymaga, aby liczba Króli partnera była już UJAWNIONA w wiedzy publicznej.
 * Jeśli wiedza o Królach partnera nie jest jeszcze znana (null), warunek zwraca FALSE.
 */
public class PairKings extends HandConstraint implements IDescribeConstraint {
    private final Set<Integer> allowedCounts;
    private final int min;
    private final int max;

    public PairKings(int... count) {
        if (count != null && count.length > 0) {
            this.allowedCounts = new HashSet<>();
            for (int c : count) this.allowedCounts.add(c);
            this.min = Arrays.stream(count).min().orElse(0);
            this.max = Arrays.stream(count).max().orElse(4);
        } else {
            this.allowedCounts = null;
            this.min = 0;
            this.max = 4;
        }
        this.includeInDescription = true;
    }

    public PairKings(int min, int max) {
        this.allowedCounts = null;
        this.min = min;
        this.max = max;
        this.includeInDescription = true;
    }

    @Override
    public boolean conforms(Call call, PositionState ps, HandSummary hs) {
        if (hs == null || hs.getCountKings() == null) return false;
        if (ps == null || ps.getPartner() == null || ps.getPartner().getPublicHandSummary() == null) return false;

        Set<Integer> partnerKings = ps.getPartner().getPublicHandSummary().getCountKings();
        if (partnerKings == null || partnerKings.isEmpty()) {
            return false; // Jeśli nie znamy dokładnej liczby Króli partnera -> FALSE
        }

        Set<Integer> ourKings = hs.getCountKings();

        for (int ourCount : ourKings) {
            for (int pCount : partnerKings) {
                int totalKings = ourCount + pCount;
                if (totalKings > 4) continue;
                if (isAllowed(totalKings)) return true;
            }
        }
        return false;
    }

    private boolean isAllowed(int total) {
        if (allowedCounts != null) {
            return allowedCounts.contains(total);
        }
        return total >= min && total <= max;
    }

    @Override
    public String describe(Call call, PositionState ps) {
        String val = (min == max) ? String.valueOf(min) : min + "-" + max;
        return "Kings: " + val + " (pair)";
    }
}
