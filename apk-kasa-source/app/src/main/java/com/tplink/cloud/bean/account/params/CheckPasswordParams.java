package com.tplink.cloud.bean.account.params;

/* JADX INFO: loaded from: classes3.dex */
public class CheckPasswordParams {
    private String appType;
    private String cloudPassword;
    private String cloudUserName;

    public CheckPasswordParams() {
    }

    public String getAppType() {
        return this.appType;
    }

    public String getCloudPassword() {
        return this.cloudPassword;
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setCloudPassword(String str) {
        this.cloudPassword = str;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public CheckPasswordParams(String str, String str2) {
        this.cloudUserName = str;
        this.cloudPassword = str2;
    }

    public CheckPasswordParams(String str, String str2, String str3) {
        this.cloudUserName = str;
        this.cloudPassword = str2;
        this.appType = str3;
    }
}
