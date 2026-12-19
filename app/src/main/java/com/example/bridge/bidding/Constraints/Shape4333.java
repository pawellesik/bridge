package com.example.bridge.bidding.Constraints;

import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.HandSummary;
import com.example.bridge.bidding.Tools.IDescribeConstraint;
import com.example.bridge.bidding.Tools.IShowsHand;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Range;
import com.example.bridge.bidding.Tools.Suit;

/**
 * Sprawdza czy ręka ma układ 4-3-3-3 (jeden kolor 4-kartowy i trzy kolory 3-kartowe).
 */
public class Shape4333 {

    public static class Shows4333 extends HandConstraint implements IShowsHand, IDescribeConstraint {
        private final Suit fourCardSuit;

        public Shows4333() {
            this(null);
        }

        public Shows4333(Suit fourCardSuit) {
            this.fourCardSuit = fourCardSuit;
            this.includeInDescription = true;
        }

        @Override
        public boolean conforms(Call call, PositionState ps, HandSummary hs) {
            if (hs == null || hs.getSuits() == null) return false;

            int count4 = 0;
            int count3 = 0;

            if (ps != null && ps.hasHand() && hs == ps.getPrivateHandSummary()) {
                for (Suit suit : Suit.values()) {
                    HandSummary.SuitSummary ss = hs.getSuits().get(suit);
                    if (ss == null) continue;
                    Range shape = ss.getShape();
                    if (shape != null) {
                        int min = shape.getMin();
                        if (min == 4) count4++;
                        else if (min == 3) count3++;
                    }
                }

                boolean exactPattern = (count4 == 1 && count3 == 3);
                if (!exactPattern) return false;

                if (fourCardSuit != null) {
                    HandSummary.SuitSummary ss4 = hs.getSuits().get(fourCardSuit);
                    return ss4 != null && ss4.getShape() != null && ss4.getShape().getMin() == 4;
                }
                return true;
            }

            count4 = 0;
            count3 = 0;

            for (Suit suit : Suit.values()) {
                HandSummary.SuitSummary ss = hs.getSuits().get(suit);
                if (ss == null) continue;
                Range shape = ss.getShape();
                if (shape != null) {
                    if (shape.getMin() <= 4 && shape.getMax() >= 4) count4++;
                    if (shape.getMin() <= 3 && shape.getMax() >= 3) count3++;
                }
            }

            if (fourCardSuit != null) {
                HandSummary.SuitSummary ss4 = hs.getSuits().get(fourCardSuit);
                boolean suit4Ok = ss4 != null && ss4.getShape() != null && ss4.getShape().getMin() <= 4 && ss4.getShape().getMax() >= 4;
                return count4 >= 1 && count3 >= 3 && suit4Ok;
            }

            return count4 >= 1 && count3 >= 3;
        }

        @Override
        public void showHand(Call call, PositionState ps, HandSummary.ShowState showHand) {
            if (showHand == null || showHand.getSuits() == null) return;
            showHand.showIsBalanced(true);
            showHand.showIsFlat(true);

            for (Suit suit : Suit.values()) {
                HandSummary.SuitSummary.ShowState ss = showHand.getSuits().get(suit);
                if (ss != null) {
                    if (fourCardSuit != null) {
                        if (suit == fourCardSuit) {
                            ss.showShape(4, 4);
                        } else {
                            ss.showShape(3, 3);
                        }
                    } else {
                        ss.showShape(3, 4);
                    }
                }
            }
        }

        @Override
        public String describe(Call call, PositionState ps) {
            return "4333 shape";
        }
    }
}
