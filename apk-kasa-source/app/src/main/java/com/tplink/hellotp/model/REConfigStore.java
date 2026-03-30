package com.tplink.hellotp.model;

/* JADX INFO: loaded from: classes3.dex */
public class REConfigStore {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static REConfigStore f21692e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConnectionInfo f21693a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConnectionInfo f21694b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WirelessSetting f21695c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WirelessSetting f21696d = null;

    private REConfigStore() {
    }

    public static REConfigStore getInstance() {
        if (f21692e == null) {
            f21692e = new REConfigStore();
        }
        return f21692e;
    }

    public WirelessSetting get2GDownlinkInfo() {
        return this.f21695c;
    }

    public ConnectionInfo get2GUplinkInfo() {
        return this.f21693a;
    }

    public WirelessSetting get5GDownlinkInfo() {
        return this.f21696d;
    }

    public ConnectionInfo get5GUplinkInfo() {
        return this.f21694b;
    }

    public void set2GDownlinkInfo(WirelessSetting wirelessSetting) {
        this.f21695c = wirelessSetting;
    }

    public void set2GUplinkInfo(ConnectionInfo connectionInfo) {
        this.f21693a = connectionInfo;
    }

    public void set5GDownlinkInfo(WirelessSetting wirelessSetting) {
        this.f21696d = wirelessSetting;
    }

    public void set5GUplinkInfo(ConnectionInfo connectionInfo) {
        this.f21694b = connectionInfo;
    }
}
