package com.tplink.hellotp.model;

import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes3.dex */
public class BaseDeviceUpdateInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContext f21600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f21601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f21602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f21603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f21604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f21605f;

    public BaseDeviceUpdateInfo(DeviceContext deviceContext) {
        setDeviceContext(deviceContext);
    }

    public DeviceContext getDeviceContext() {
        return this.f21600a;
    }

    public String getFwReleaseLog() {
        return this.f21603d;
    }

    public String getFwType() {
        return this.f21601b;
    }

    public String getFwUrl() {
        return this.f21604e;
    }

    public String getFwVer() {
        return this.f21602c;
    }

    public String getReleaseDate() {
        return this.f21605f;
    }

    public void setDeviceContext(DeviceContext deviceContext) {
        this.f21600a = deviceContext;
    }

    public void setFwReleaseLog(String str) {
        this.f21603d = str;
    }

    public void setFwType(String str) {
        this.f21601b = str;
    }

    public void setFwUrl(String str) {
        this.f21604e = str;
    }

    public void setFwVer(String str) {
        this.f21602c = str;
    }

    public void setReleaseDate(String str) {
        this.f21605f = str;
    }
}
