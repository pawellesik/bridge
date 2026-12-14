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
 * Sprawdza czy ręka ma układ 6-5-1-1 (jeden kolor 6-kartowy, jeden 5-kartowy i dwa singlefony).
 */
public class Shape6511 {

    public static class Shows6511 extends HandConstraint implements IShowsHand, IDescribeConstraint {
        private final Suit suit6;
        private final Suit suit5;

        public Shows6511() {
            this(null, null);
        }

        public Shows6511(Suit suit6) {
            this(suit6, null);
        }

        public Shows6511(Suit suit6, Suit suit5) {
            this.suit6 = suit6;
            this.suit5 = suit5;
            this.includeInDescription = true;
        }

        @Override
        public boolean conforms(Call call, PositionState ps, HandSummary hs) {
            if (hs == null || hs.getSuits() == null) return false;

            Suit s6 = this.suit6;
            Suit s5 = this.suit5;
            if (s6 == null && s5 == null) {
                s6 = getSuit(null, call);
            }

            if (ps != null && ps.hasHand() && hs == ps.getPrivateHandSummary()) {
                int exact6 = 0;
                int exact5 = 0;
                int exact1 = 0;
                for (Suit suit : Suit.values()) {
                    HandSummary.SuitSummary ss = hs.getSuits().get(suit);
                    if (ss == null) continue;
                    Range shape = ss.getShape();
                    if (shape != null) {
                        if (shape.getMin() == 6) exact6++;
                        if (shape.getMin() == 5) exact5++;
                        if (shape.getMin() == 1) exact1++;
                    }
                }
                boolean exactMatch = (exact6 == 1 && exact5 == 1 && exact1 == 2);
                if (!exactMatch) return false;

                if (s6 != null) {
                    HandSummary.SuitSummary ss6 = hs.getSuits().get(s6);
                    if (ss6 == null || ss6.getShape() == null || ss6.getShape().getMin() != 6) return false;
                }
                if (s5 != null) {
                    HandSummary.SuitSummary ss5 = hs.getSuits().get(s5);
                    if (ss5 == null || ss5.getShape() == null || ss5.getShape().getMin() != 5) return false;
                }
                return true;
            }

            int count6 = 0;
            int count5 = 0;
            int count1 = 0;

            for (Suit suit : Suit.values()) {
                HandSummary.SuitSummary ss = hs.getSuits().get(suit);
                if (ss == null) continue;
                Range shape = ss.getShape();
                if (shape != null) {
                    if (shape.getMin() <= 6 && shape.getMax() >= 6) count6++;
                    if (shape.getMin() <= 5 && shape.getMax() >= 5) count5++;
                    if (shape.getMin() <= 1 && shape.getMax() >= 1) count1++;
                }
            }

            if (s6 != null) {
                HandSummary.SuitSummary ss6 = hs.getSuits().get(s6);
                if (ss6 == null || ss6.getShape() == null || ss6.getShape().getMin() > 6 || ss6.getShape().getMax() < 6) return false;
            }
            if (s5 != null) {
                HandSummary.SuitSummary ss5 = hs.getSuits().get(s5);
                if (ss5 == null || ss5.getShape() == null || ss5.getShape().getMin() > 5 || ss5.getShape().getMax() < 5) return false;
            }

            return count6 >= 1 && count5 >= 1 && count1 >= 2;
        }

        @Override
        public void showHand(Call call, PositionState ps, HandSummary.ShowState showHand) {
            if (showHand == null || showHand.getSuits() == null) return;

            Suit s6 = this.suit6;
            Suit s5 = this.suit5;
            if (s6 == null && s5 == null) {
                s6 = getSuit(null, call);
            }

            for (Suit suit : Suit.values()) {
                HandSummary.SuitSummary.ShowState ss = showHand.getSuits().get(suit);
                if (ss != null) {
                    if (s6 != null && suit == s6) {
                        ss.showShape(6, 6);
                    } else if (s5 != null && suit == s5) {
                        ss.showShape(5, 5);
                    } else {
                        ss.showShape(1, 6);
                    }
                }
            }
        }

        @Override
        public String describe(Call call, PositionState ps) {
            return "6511 shape";
        }
    }
}
