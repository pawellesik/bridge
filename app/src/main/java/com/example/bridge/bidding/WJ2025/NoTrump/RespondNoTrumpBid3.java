package com.example.bridge.bidding.WJ2025.NoTrump;

import com.example.bridge.bidding.Conventions.BlackwoodWJ2025;
import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class RespondNoTrumpBid3 extends WJ2025 {

    public static PositionCalls oneNT_2C_2D_3H_3S(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2C_2H_3S_3NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Call.PASS, FLAT, ruleShow(1), id("RespondNoTrumpBid2.oneNT_2C_2H_3S_3NT _pass")),
                shows(Bid._4H, ruleShow(1), id("RespondNoTrumpBid2.oneNT_2C_2H_3S_3NT _4H")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

    public static PositionCalls oneNT_2C_2S_3H_3NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(BlackwoodWJ2025.initiateConvention(ps));
        choices.addRules(
                shows(Call.PASS, FLAT, ruleShow(1), id("RespondNoTrumpBid2.oneNT_2C_2S_3H_3NT _pass")),
                shows(Bid._4S, ruleShow(1), id("RespondNoTrumpBid2.oneNT_2C_2S_3H_3NT _4S")),
                partnerBids(RecursionWJ2025::recursionFindFitGame)
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }

}
