package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.ListingRequest;
import com.tplinkra.iot.device.AbstractDevice;

/* JADX INFO: loaded from: classes7.dex */
public class ListFFSSessionsRequest extends ListingRequest {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.listFFSSessions;
    }
}
