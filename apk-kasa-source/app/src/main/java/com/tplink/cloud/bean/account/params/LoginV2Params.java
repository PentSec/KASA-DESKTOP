package com.tplink.cloud.bean.account.params;

/* JADX INFO: loaded from: classes3.dex */
public class LoginV2Params {
    private String appType;
    private String appVersion;
    private String cloudPassword;
    private String cloudUserName;
    private String platform;
    private boolean refreshTokenNeeded;
    private boolean supportBindAccount;
    private String terminalBindCode;
    private String terminalMeta;
    private String terminalName;
    private String terminalUUID;

    public String getAppType() {
        return this.appType;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getCloudPassword() {
        return this.cloudPassword;
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getTerminalBindCode() {
        return this.terminalBindCode;
    }

    public String getTerminalMeta() {
        return this.terminalMeta;
    }

    public String getTerminalName() {
        return this.terminalName;
    }

    public String getTerminalUUID() {
        return this.terminalUUID;
    }

    public boolean isRefreshTokenNeeded() {
        return this.refreshTokenNeeded;
    }

    public boolean isSupportBindAccount() {
        return this.supportBindAccount;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setCloudPassword(String str) {
        this.cloudPassword = str;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public void setRefreshTokenNeeded(boolean z11) {
        this.refreshTokenNeeded = z11;
    }

    public void setSupportBindAccount(boolean z11) {
        this.supportBindAccount = z11;
    }

    public void setTerminalBindCode(String str) {
        this.terminalBindCode = str;
    }

    public void setTerminalMeta(String str) {
        this.terminalMeta = str;
    }

    public void setTerminalName(String str) {
        this.terminalName = str;
    }

    public void setTerminalUUID(String str) {
        this.terminalUUID = str;
    }
}
