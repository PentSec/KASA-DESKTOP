package com.tplinkra.iot.devices.hub.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.hub.AbstractHub;

/* JADX INFO: loaded from: classes7.dex */
public class GetHubDeviceStatisticsRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractHub.getHubDeviceStatistics;
    }
}
