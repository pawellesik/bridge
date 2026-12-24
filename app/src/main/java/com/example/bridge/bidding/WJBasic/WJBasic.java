package com.example.bridge.bidding.WJBasic;

import com.example.bridge.bidding.Tools.Bidder;
import com.example.bridge.bidding.Tools.IBiddingSystem;
import com.example.bridge.bidding.Tools.PositionCalls;
import com.example.bridge.bidding.Tools.PositionRole;
import com.example.bridge.bidding.Tools.PositionState;
import com.example.bridge.bidding.Tools.Range;
import com.example.bridge.bidding.WJBasic.OpenWJBasic;

public class WJBasic extends Bidder implements IBiddingSystem {
    public static Range openRange13(PositionState ps) {
        int min = (ps != null && ps.getSeat() >= 3) ? 11 : 12;
        return new Range(min, 13);
    }

    public static Range openRange14(PositionState ps) {
        int min = (ps != null && ps.getSeat() >= 3) ? 11 : 12;
        return new Range(min, 14);
    }

    public static Range openRange15(PositionState ps) {
        int min = (ps != null && ps.getSeat() >= 3) ? 11 : 12;
        return new Range(min, 15);
    }

    public static Range openRange16(PositionState ps) {
        int min = (ps != null && ps.getSeat() >= 3) ? 11 : 12;
        return new Range(min, 16);
    }

    public static Range openRange17(PositionState ps) {
        int min = (ps != null && ps.getSeat() >= 3) ? 11 : 12;
        return new Range(min, 17);
    }


    @Override
    public PositionCalls getPositionCalls(PositionState ps) {
        PositionCalls choices;
        if (ps.getRole() == PositionRole.Opener && ps.getRoleRound() == 1) {
            choices = OpenWJBasic.getOpenPositionCalls(ps);
        } else {
            choices = new PositionCalls(ps);
            //choices.addRules(CompeteWJ2025::compBids);
        }

        return choices;
    }


}
