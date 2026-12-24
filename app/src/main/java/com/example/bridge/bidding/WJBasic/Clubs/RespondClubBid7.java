package com.example.bridge.bidding.WJBasic.Clubs;

import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.WJ.CompeteWJ;
import com.example.bridge.bidding.WJ.RecursionWJ;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondClubBid7 extends WJ2025 {

    //-----------------------------------------------------------------------------------------------------------------
    //----------------------------------------------- bez rules -------------------------------------------------------
    //-----------------------------------------------------------------------------------------------------------------

    public static PositionCalls oneClub(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                //shows(Bid._2NT, BID_15_34, note("Forcing question"), ruleShow(1), id("RespondTwoHeartsBid1.twoHearts _3C")),
                //properties(new Call[]{Bid._2NT}, OpenTwoHearts2::twoHearts_2NT, false),
                partnerBids(RecursionWJ::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ.compBids(ps));
        return choices;
    }


}
