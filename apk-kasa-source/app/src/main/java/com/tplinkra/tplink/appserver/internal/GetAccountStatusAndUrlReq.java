package com.tplinkra.tplink.appserver.internal;

/* JADX INFO: loaded from: classes7.dex */
public class GetAccountStatusAndUrlReq {
    private String appType;
    private String cloudUserName;
    private String regionCode;

    public String getAppType() {
        return this.appType;
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public String getRegionCode() {
        return this.regionCode;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public void setRegionCode(String str) {
        this.regionCode = str;
    }
}
