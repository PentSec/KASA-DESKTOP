package com.tplinkra.tplink.appserver.impl;

/* JADX INFO: loaded from: classes7.dex */
public class GetAppVersionsRequest extends AppServerRequest {
    private String appPackageName;
    private String locale;
    private String platform;
    private Integer versionCode;

    public String getAppPackageName() {
        return this.appPackageName;
    }

    public String getLocale() {
        return this.locale;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "getAppVersions";
    }

    public String getPlatform() {
        return this.platform;
    }

    public Integer getVersionCode() {
        return this.versionCode;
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

    public void setVersionCode(Integer num) {
        this.versionCode = num;
    }
}
