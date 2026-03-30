package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class EraseRuntimeStatsRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "eraseRuntimeStats";
    }
}
