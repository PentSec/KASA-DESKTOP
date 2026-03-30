package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class GetRealTimePowerConsumptionRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "getRealTimePowerConsumption";
    }
}
