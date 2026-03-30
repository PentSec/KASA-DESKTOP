package com.tplink.cloud.bean.mfa.params;

/* JADX INFO: loaded from: classes3.dex */
public class EmailBindParams {
    private String appType;
    private String cloudPassword;
    private String code;
    private String email;
    private String emailBindProcessId;
    private String locale;
    private String mobile;
    private String terminalUUID;

    public String getAppType() {
        return this.appType;
    }

    public String getCloudPassword() {
        return this.cloudPassword;
    }

    public String getCode() {
        return this.code;
    }

    public String getEmail() {
        return this.email;
    }

    public String getEmailBindProcessId() {
        return this.emailBindProcessId;
    }

    public String getLocale() {
        return this.locale;
    }

    public String getMobile() {
        return this.mobile;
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

    public void setCode(String str) {
        this.code = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setEmailBindProcessId(String str) {
        this.emailBindProcessId = str;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setTerminalUUID(String str) {
        this.terminalUUID = str;
    }
}
