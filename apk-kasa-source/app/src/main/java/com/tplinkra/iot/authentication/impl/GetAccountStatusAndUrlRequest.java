package com.tplinkra.iot.authentication.impl;

import com.tplinkra.tplink.appserver.impl.AppServerRequest;

/* JADX INFO: loaded from: classes7.dex */
public class GetAccountStatusAndUrlRequest extends AppServerRequest {
    private String appType;
    private String cloudUserName;
    private String regionCode;

    public String getAppType() {
        return this.appType;
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "getAccountStatusAndUrl";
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
