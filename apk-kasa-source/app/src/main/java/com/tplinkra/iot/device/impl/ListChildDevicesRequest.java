package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.ListingRequest;
import com.tplinkra.iot.device.AbstractDevice;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ListChildDevicesRequest extends ListingRequest {
    private Long accountIdNeedToVerify;
    private List<String> deviceIds;

    public Long getAccountIdNeedToVerify() {
        return this.accountIdNeedToVerify;
    }

    public List<String> getDeviceIds() {
        return this.deviceIds;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.listChildDevices;
    }

    public void setAccountIdNeedToVerify(Long l11) {
        this.accountIdNeedToVerify = l11;
    }

    public void setDeviceIds(List<String> list) {
        this.deviceIds = list;
    }
}
