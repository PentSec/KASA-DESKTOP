package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class GetPowerConsumptionDailyStatsRequest extends Request {
    private Integer month;
    private Integer year;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "getPowerConsumptionDailyStats";
    }

    public Integer getMonth() {
        return this.month;
    }

    public Integer getYear() {
        return this.year;
    }

    public void setMonth(Integer num) {
        this.month = num;
    }

    public void setYear(Integer num) {
        this.year = num;
    }
}
