package com.tplinkra.iot.discovery.impl;

import com.tplinkra.iot.authentication.model.UserCondition;
import com.tplinkra.iot.common.ListingRequest;
import com.tplinkra.iot.devices.common.DeviceCondition;

/* JADX INFO: loaded from: classes7.dex */
public class ListDiscoveredDevicesRequest extends ListingRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceCondition f72879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private UserCondition f72880b;

    public DeviceCondition getDeviceFilters() {
        return this.f72879a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "listDiscoveredDevices";
    }

    public UserCondition getUserFilters() {
        return this.f72880b;
    }

    public void setDeviceFilters(DeviceCondition deviceCondition) {
        this.f72879a = deviceCondition;
    }

    public void setUserFilters(UserCondition userCondition) {
        this.f72880b = userCondition;
    }
}
