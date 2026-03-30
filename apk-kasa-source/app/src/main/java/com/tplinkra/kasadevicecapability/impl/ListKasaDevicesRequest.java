package com.tplinkra.kasadevicecapability.impl;

import com.tplinkra.iot.common.ListingRequest;

/* JADX INFO: loaded from: classes7.dex */
public class ListKasaDevicesRequest extends ListingRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73193a;

    public String getCapability() {
        return this.f73193a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "listKasaDevices";
    }

    public void setCapability(String str) {
        this.f73193a = str;
    }
}
