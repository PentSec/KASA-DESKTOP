package com.tplink.libtdp.bean.camera;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class TDPCameraEncryptResult {

    @c("connect_ssid")
    private String connectSsid;

    @c("connect_type")
    private String connectType;

    @c("device_id")
    private String deviceId;

    @c("http_port")
    private int httpPort;

    @c("last_alarm_time")
    private String lastAlarmTime;

    @c("last_alarm_type")
    private String lastAlarmType;

    @c("owner")
    private String owner;

    @c("sd_status")
    private String sdStatus;

    public String getConnectSsid() {
        return this.connectSsid;
    }

    public String getConnectType() {
        return this.connectType;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getHttpPort() {
        return this.httpPort;
    }

    public String getLastAlarmTime() {
        return this.lastAlarmTime;
    }

    public String getLastAlarmType() {
        return this.lastAlarmType;
    }

    public String getOwner() {
        return this.owner;
    }

    public String getSdStatus() {
        return this.sdStatus;
    }
}
