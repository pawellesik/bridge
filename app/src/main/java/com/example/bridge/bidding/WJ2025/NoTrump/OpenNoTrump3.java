package com.example.bridge.bidding.WJ2025.NoTrump;

import com.example.bridge.bidding.Tools.Bid;
import com.example.bridge.bidding.Tools.Call;
import com.example.bridge.bidding.Tools.HandConstraint;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Suit;
import com.example.bridge.bidding.WJ2025.CompeteWJ2025;
import com.example.bridge.bidding.WJ2025.RecursionWJ2025;
import com.example.bridge.bidding.WJ2025.WJ2025;

public class OpenNoTrump3 extends WJ2025 {


    public static PositionCalls oneNT_3H_3S_3NT(PositionState ps) {
        PositionCalls choices = new PositionCalls(ps);
        choices.addRules(
                shows(Call.PASS, stopped(Suit.Hearts), id("OpenNoTrump3.oneNT_3H_3S_3NT PASS")),
                shows(Bid._5C, fit(8), id("OpenNoTrump3.oneNT_3H_3S_3NT _5C")),
                shows(Bid._5D, fit(8), id("OpenNoTrump3.oneNT_3H_3S_3NT _5D"))
        );
        choices.addRules(CompeteWJ2025.compBids(ps));
        return choices;
    }
}
