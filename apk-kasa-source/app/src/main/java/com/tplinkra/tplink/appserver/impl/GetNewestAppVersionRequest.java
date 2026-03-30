package com.tplinkra.tplink.appserver.impl;

/* JADX INFO: loaded from: classes7.dex */
public class GetNewestAppVersionRequest extends AppServerRequest {
    private String appPackageName;
    private String locale;
    private String platform;

    public String getAppPackageName() {
        return this.appPackageName;
    }

    public String getLocale() {
        return this.locale;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "getNewestAppVersion";
    }

    public String getPlatform() {
        return this.platform;
    }

    public void setAppPackageName(String str) {
        this.appPackageName = str;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }
}
