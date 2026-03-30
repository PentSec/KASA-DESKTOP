package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class GetPowerConsumptionMonthlyStatsRequest extends Request {
    private Integer year;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "getPowerConsumptionMonthlyStats";
    }

    public Integer getYear() {
        return this.year;
    }

    public void setYear(Integer num) {
        this.year = num;
    }
}
