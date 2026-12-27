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

/**
 * Constraint sprawdzający i pokazujący posiadanie Damy w danym kolorze (lub w kolorze atutowym).
 */
public class HasQueen extends HandConstraint implements IShowsHand, IDescribeConstraint {
    private final Suit suit;
    private final boolean desiredValue;

    public HasQueen(boolean desiredValue) {
        this(null, desiredValue);
    }

    public HasQueen(Suit suit, boolean desiredValue) {
        this.suit = suit;
        this.desiredValue = desiredValue;
        this.includeInDescription = true;
    }

    @Override
    public boolean conforms(Call call, PositionState ps, HandSummary hs) {
        Suit actualSuit = (suit != null) ? suit : (ps != null ? ps.getPairState().getTrumpSuit() : null);
        if (actualSuit != null && ps != null && ps.getHand() != null) {
            boolean hasIt = ps.getHand().contains(new Card(Rank.Queen, actualSuit));
            return hasIt == desiredValue;
        }
        if (actualSuit != null && hs != null && hs.getSuits().get(actualSuit) != null) {
            Boolean q = hs.getSuits().get(actualSuit).getHaveQueen();
            if (q != null) return q == desiredValue;
        }
        return true;
    }

    @Override
    public void showHand(Call call, PositionState ps, HandSummary.ShowState showHand) {
        Suit actualSuit = (suit != null) ? suit : (ps != null ? ps.getPairState().getTrumpSuit() : null);
        if (actualSuit != null && showHand.getSuits().get(actualSuit) != null) {
            showHand.getSuits().get(actualSuit).showHaveQueen(desiredValue);
        }
    }

    @Override
    public String describe(Call call, PositionState ps) {
        Suit actualSuit = (suit != null) ? suit : (ps != null ? ps.getPairState().getTrumpSuit() : null);
        String suitName = actualSuit != null ? actualSuit.toSymbol() : "trump";
        return desiredValue ? "Queen " + suitName : "no Queen " + suitName;
    }
}
