package com.example.bridge.bidding.Constraints;

import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.HandSummary;
import com.example.bridge.bidding.Tools.IDescribeConstraint;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;

public class TransferSuit extends HandConstraint implements IDescribeConstraint {
    private final Suit targetSuit;

    public TransferSuit(Suit targetSuit) {
        this.targetSuit = targetSuit;
    }

    public Suit getTargetSuit() {
        return targetSuit;
    }

    @Override
    public boolean conforms(Call call, PositionState ps, HandSummary hs) {
        return true;
    }

    @Override
    public String describe(Call call, PositionState ps) {
        return "transfer to " + (targetSuit != null ? targetSuit.toSymbol() : "");
    }
}
