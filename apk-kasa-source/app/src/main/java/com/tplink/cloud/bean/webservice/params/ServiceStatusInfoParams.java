package com.tplink.cloud.bean.webservice.params;

import com.google.gson.e;

/* JADX INFO: loaded from: classes3.dex */
public class ServiceStatusInfoParams {
    private String appType;

    /* JADX INFO: renamed from: os, reason: collision with root package name */
    private String f10518os;
    private e serviceStatusInfo;
    private String terminalUUID;

    public ServiceStatusInfoParams() {
    }

    public String getAppType() {
        return this.appType;
    }

    public String getOs() {
        return this.f10518os;
    }

    public e getServiceStatusInfo() {
        return this.serviceStatusInfo;
    }

    public String getTerminalUUID() {
        return this.terminalUUID;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setOs(String str) {
        this.f10518os = str;
    }

    public void setServiceStatusInfo(e eVar) {
        this.serviceStatusInfo = eVar;
    }

    public void setTerminalUUID(String str) {
        this.terminalUUID = str;
    }

    public ServiceStatusInfoParams(String str, String str2, String str3, e eVar) {
        this.appType = str;
        this.f10518os = str2;
        this.terminalUUID = str3;
        this.serviceStatusInfo = eVar;
    }
}
