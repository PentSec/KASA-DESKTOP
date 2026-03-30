package com.tplinkra.iot.devices.rangeextender.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender;

/* JADX INFO: loaded from: classes7.dex */
public class RestartNetworkInterfaceRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractRangeExtender.restartNetworkInterface;
    }
}
