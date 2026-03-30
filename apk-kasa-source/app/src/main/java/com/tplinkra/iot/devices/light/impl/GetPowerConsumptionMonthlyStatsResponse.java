package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.common.Stat;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GetPowerConsumptionMonthlyStatsResponse extends Response {
    List<Stat> stats;

    public List<Stat> getStats() {
        return this.stats;
    }

    public void setStats(List<Stat> list) {
        this.stats = list;
    }
}
