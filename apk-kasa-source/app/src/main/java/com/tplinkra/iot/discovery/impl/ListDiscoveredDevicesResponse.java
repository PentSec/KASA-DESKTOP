package com.tplinkra.iot.discovery.impl;

import com.tplinkra.iot.authentication.model.UserCondition;
import com.tplinkra.iot.common.ListingResponse;
import com.tplinkra.iot.devices.common.DeviceCondition;

/* JADX INFO: loaded from: classes7.dex */
public class ListDiscoveredDevicesResponse extends ListingResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f72881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceCondition f72882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private UserCondition f72883c;

    public DeviceCondition getDeviceFilters() {
        return this.f72882b;
    }

    public Boolean getDiscoveryRunning() {
        return this.f72881a;
    }

    public UserCondition getUserFilters() {
        return this.f72883c;
    }

    public void setDeviceFilters(DeviceCondition deviceCondition) {
        this.f72882b = deviceCondition;
    }

    public void setDiscoveryRunning(Boolean bool) {
        this.f72881a = bool;
    }

    public void setUserFilters(UserCondition userCondition) {
        this.f72883c = userCondition;
    }
}
