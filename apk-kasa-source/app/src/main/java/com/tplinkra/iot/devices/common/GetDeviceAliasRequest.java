package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceAliasRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractRangeExtender.getDeviceAlias;
    }
}
