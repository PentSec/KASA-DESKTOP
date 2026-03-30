package com.tplinkra.tpcommon.tpclient;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTResponse;

/* JADX INFO: loaded from: classes7.dex */
public class TPDeviceResponse {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SDKLogger f73666d = SDKLogger.v(TPDeviceResponse.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected IOTResponse f73667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Exception f73668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f73669c;

    public TPDeviceResponse() {
    }

    public IOTResponse getCloudResponse() {
        return this.f73667a;
    }

    public Exception getException() {
        return this.f73668b;
    }

    public String getResponse() {
        return this.f73669c;
    }

    public TPDeviceResponse(IOTResponse iOTResponse, Exception exc, String str) {
        this.f73667a = iOTResponse;
        this.f73668b = exc;
        this.f73669c = str;
    }
}
