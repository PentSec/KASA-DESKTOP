package com.tplink.iot.cloud.bean.auth.result;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ServerInfoResult {
    private String appServerUrl;
    private String cloudGatewayUrl;
    private String securityServerUrl;

    @c("subsubscriptionServerUrl")
    private String subSubscriptionServerUrl;

    public String getAppServerUrl() {
        return this.appServerUrl;
    }

    public String getCloudGatewayUrl() {
        return this.cloudGatewayUrl;
    }

    public String getSecurityServerUrl() {
        return this.securityServerUrl;
    }

    public String getSubSubscriptionServerUrl() {
        return this.subSubscriptionServerUrl;
    }

    public void setAppServerUrl(String str) {
        this.appServerUrl = str;
    }

    public void setCloudGatewayUrl(String str) {
        this.cloudGatewayUrl = str;
    }

    public void setSecurityServerUrl(String str) {
        this.securityServerUrl = str;
    }

    public void setSubSubscriptionServerUrl(String str) {
        this.subSubscriptionServerUrl = str;
    }
}
