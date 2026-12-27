package com.example.bridge.bidding.Constraints;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.StaticConstraint;
import com.example.bridge.bidding.Tools.Suit;

import java.util.Arrays;

/**
 * Sprawdza, czy kolor/atut aktualnego najwyższego kontraktu na stole zgadza się z podanym kolorem (kolorami).
 */
public class CurrentContractSuit extends StaticConstraint {
    private final Suit[] targetSuits;

    public CurrentContractSuit(Suit... targetSuits) {
        this.targetSuits = targetSuits;
    }

    @Override
    public boolean conforms(Call call, PositionState ps) {
        Bid currentTableBid = ps.getBiddingState().getContract().getBid();
        if (currentTableBid == null) return false;

        Suit currentSuit = currentTableBid.getSuit();
        if (currentSuit == null) return false;

        if (targetSuits == null || targetSuits.length == 0) return true;

        for (Suit s : targetSuits) {
            if (s == currentSuit) return true;
        }
        return false;
    }

    @Override
    public String getLogDescription(Call call, PositionState ps) {
        Bid currentTableBid = ps.getBiddingState().getContract().getBid();
        Suit currentSuit = currentTableBid != null ? currentTableBid.getSuit() : null;
        return "current contract suit on table is " + currentSuit + " (expected: " + Arrays.toString(targetSuits) + ")";
    }
}
