package com.example.bridge.bidding.WJ2025.Clubs;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondClubBid2 extends WJ2025 {



    public static PositionCalls oneClub_1D_4C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_3H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_3D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_3C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
    public static PositionCalls oneClub_1D_2H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2D(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2C(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_1H(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
