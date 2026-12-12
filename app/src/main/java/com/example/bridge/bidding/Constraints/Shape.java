package com.example.bridge.bidding.Constraints;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.HandSummary;
import com.example.bridge.bidding.Tools.IDescribeConstraint;
import com.example.bridge.bidding.Tools.IShowsHand;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Range;
import com.example.bridge.bidding.Tools.Suit;

/**
 * Podstawowa klasa do definiowania układu (długości kolorów) w ręce.
 * Pozwala określić ile kart w danym kolorze musi posiadać gracz.
 */
public class Shape {
    /**
     * Sprawdza wymaganą długość koloru bez jej deklarowania w wiedzy publicznej.
     */
    public static class HasShape extends HandConstraint {
        protected final Suit suit;
        protected final int min;
        protected final int max;

        public HasShape(Suit suit, int min, int max) {
            this.suit = suit;
            this.min = min;
            this.max = max;
            this.includeInDescription = true;
        }

        @Override
        public boolean conforms(Call call, PositionState ps, HandSummary hs) {
            Suit s = getSuit(this.suit, call);
            if (s != null) {
                Range shape = hs.getSuits().get(s).getShape();
                return (shape.getMax() >= min && shape.getMin() <= max);
            }
            return false;
        }
    }

    /**
     * Pokazuje partnerowi informację o posiadanej liczbie kart w danym kolorze.
     */
    public static class ShowsShape extends HasShape implements IShowsHand, IDescribeConstraint {
        public ShowsShape(Suit suit, int min, int max) {
            super(suit, min, max);
        }

        @Override
        public void showHand(Call call, PositionState ps, HandSummary.ShowState showHand) {
            Suit s = getSuit(this.suit, call);
            if (s != null) {
                showHand.getSuits().get(s).showShape(min, max);
            }
        }

        @Override
        public String describe(Call call, PositionState ps) {
            Suit s = getSuit(this.suit, call);
            if (s != null) {
                String rangeStr;
                if (min == max) {
                    rangeStr = String.valueOf(min);
                } else if (min > 0) {
                    rangeStr = (max >= 7) ? min + "+" : min + "-" + max;
                } else if (max < 5) {
                    int maxx = max + 1;
                    rangeStr = maxx + "-";
                } else {
                    rangeStr = min + "-" + max;
                }
                return rangeStr + " " + s.toSymbol();
            }
            return null;
        }
    }

    /**
     * Pokazuje partnerowi informację o minimalnej liczbie kart w pozostałych kolorach.
     */
    public static class ShowsOthersShape extends HandConstraint implements IShowsHand, IDescribeConstraint {
        private final Suit skipSuit;
        private final int min;

        public ShowsOthersShape(Suit skipSuit, int min) {
            this.skipSuit = skipSuit;
            this.min = min;
        }

        private Suit getSkipSuit(Call call, PositionState ps) {
            if (skipSuit != null) return skipSuit;
            Suit last = ps.getPairState().getLastShownSuit();
            if (last != null) return last;
            if (call instanceof Bid) return ((Bid) call).getSuit();
            return null;
        }

        @Override
        public boolean conforms(Call call, PositionState ps, HandSummary hs) {
            Suit skip = getSkipSuit(call, ps);
            for (Suit s : Suit.values()) {
                if (s != skip) {
                    if (hs.getSuits().get(s).getShape().getMax() < min) return false;
                }
            }
            return true;
        }

        @Override
        public void showHand(Call call, PositionState ps, HandSummary.ShowState showHand) {
            Suit skip = getSkipSuit(call, ps);
            for (Suit s : Suit.values()) {
                if (s != skip) {
                    showHand.getSuits().get(s).showShape(min, 13);
                }
            }
        }

        @Override
        public String describe(Call call, PositionState ps) {
            return "others at least " + min;
        }
    }

    /**
     * Uproszczona wersja sprawdzająca tylko minimalną liczbę kart w kolorze.
     */
    public static class HasMinShape extends HandConstraint {
        protected final Suit suit;
        protected final int min;

        public HasMinShape(Suit suit, int min) {
            this.suit = suit;
            this.min = min;
        }

        public HasMinShape(int min) {
            this(null, min);
        }

        @Override
        public boolean conforms(Call call, PositionState ps, HandSummary hs) {
            Suit s = getSuit(this.suit, call);
            if (s != null) {
                return hs.getSuits().get(s).getShape().getMin() >= min;
            }
            return false;
        }
    }

    /**
     * Uproszczona wersja sprawdzająca maksymalną liczbę kart w kolorze.
     */
    public static class HasMaxShape extends HandConstraint {
        protected final Suit suit;
        protected final int max;

        public HasMaxShape(Suit suit, int max) {
            this.suit = suit;
            this.max = max;
        }

        public HasMaxShape(int max) {
            this(null, max);
        }

        @Override
        public boolean conforms(Call call, PositionState ps, HandSummary hs) {
            Suit s = getSuit(this.suit, call);
            if (s != null) {
                return hs.getSuits().get(s).getShape().getMax() <= max;
            }
            return false;
        }
    }
}