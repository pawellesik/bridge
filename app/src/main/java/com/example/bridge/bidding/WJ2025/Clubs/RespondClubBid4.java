package com.example.bridge.bidding.WJ2025.Clubs;

import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondClubBid4 extends WJ2025 {

    public static PositionCalls oneClub_1D_2NT_3C_3D(PositionState ps) {//todo ?
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, RESPOND_15_34, note("forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT_3C_3H(PositionState ps) {//todo ?
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, RESPOND_15_34, note("forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT_3C_3S(PositionState ps) {//todo ?
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, RESPOND_15_34, note("forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT_3C_2D(PositionState ps) {//todo ?
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, RESPOND_15_34, note("forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT_3C_2H(PositionState ps) {//todo ?
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, RESPOND_15_34, note("forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneClub_1D_2NT_3C_2S(PositionState ps) {//todo ?
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, RESPOND_15_34, note("forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

}
