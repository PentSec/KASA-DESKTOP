package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.ListingRequest;
import com.tplinkra.iot.device.AbstractDevice;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ListAccountDeviceRequest extends ListingRequest {
    private List<Long> accountIds;
    private List<String> deviceIds;
    private Boolean summary;

    public List<Long> getAccountIds() {
        return this.accountIds;
    }

    public List<String> getDeviceIds() {
        return this.deviceIds;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.listAccountDevices;
    }

    public Boolean getSummary() {
        return this.summary;
    }

    public void setAccountIds(List<Long> list) {
        this.accountIds = list;
    }

    public void setDeviceIds(List<String> list) {
        this.deviceIds = list;
    }

    public void setSummary(Boolean bool) {
        this.summary = bool;
    }
}
