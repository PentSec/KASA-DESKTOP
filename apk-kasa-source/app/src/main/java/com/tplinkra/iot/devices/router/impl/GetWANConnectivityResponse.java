package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetWANConnectivityResponse extends Response {
    private InternetStatus internetStatus;

    public InternetStatus getInternetStatus() {
        return this.internetStatus;
    }

    public void setInternetStatus(InternetStatus internetStatus) {
        this.internetStatus = internetStatus;
    }
}
