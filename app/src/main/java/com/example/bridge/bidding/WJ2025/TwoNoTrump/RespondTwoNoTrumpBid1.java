package com.example.bridge.bidding.WJ2025.TwoNoTrump;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondTwoNoTrumpBid1 extends WJ2025 {

    public static PositionCalls twoNoTrump(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Bid._3S,  ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _3S")),
                shows(Bid._3H,  note("asking for shortness"), ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _3H")),
                shows(Bid._3D,  ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _3D")),
                shows(Bid._3C,  ruleShow(1), id("RespondTwoNoTrumpBid1.twoNoTrump _3C")),

                properties(new Call[]{Bid._3H}, OpenTwoNoTrumpBid2::twoNoTrump_3H, true),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }


}
