package com.tplink.cloud.bean.mfa.params;

/* JADX INFO: loaded from: classes3.dex */
public class TerminalParams {
    private String appType;
    private String cloudPassword;
    private String cloudUserName;
    private String locale;
    private String terminalUUID;

    public TerminalParams() {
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

    public String getLocale() {
        return this.locale;
    }

    public String getTerminalUUID() {
        return this.terminalUUID;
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

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setTerminalUUID(String str) {
        this.terminalUUID = str;
    }

    public TerminalParams(String str, String str2, String str3) {
        this.cloudUserName = str;
        this.cloudPassword = str2;
        this.appType = str3;
    }

    public TerminalParams(String str, String str2, String str3, String str4) {
        this.cloudUserName = str;
        this.cloudPassword = str2;
        this.appType = str3;
        this.terminalUUID = str4;
    }

    public TerminalParams(String str, String str2, String str3, String str4, String str5) {
        this.cloudUserName = str;
        this.cloudPassword = str2;
        this.appType = str3;
        this.terminalUUID = str4;
        this.locale = str5;
    }
}
