package com.tplinkra.tplink.appserver.internal;

/* JADX INFO: loaded from: classes7.dex */
class GetNewestAppVersionReq {
    private String appPackageName;
    private String locale;
    private String platform;

    GetNewestAppVersionReq() {
    }

    public String getAppPackageName() {
        return this.appPackageName;
    }

    public String getLocale() {
        return this.locale;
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
