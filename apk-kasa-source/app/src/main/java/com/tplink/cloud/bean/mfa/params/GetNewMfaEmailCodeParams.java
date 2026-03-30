package com.tplink.cloud.bean.mfa.params;

import z3.c;

/* JADX INFO: loaded from: classes3.dex */
public class GetNewMfaEmailCodeParams {
    private String appType;
    private String locale;

    @c("MFAEmailChangeId")
    private String mfaEmailChangeID;

    @c("newMFAEmail")
    private String newMfaEmail;
    private String terminalUUID;

    public GetNewMfaEmailCodeParams() {
    }

    public String getAppType() {
        return this.appType;
    }

    public String getLocale() {
        return this.locale;
    }

    public String getMfaEmailChangeID() {
        return this.mfaEmailChangeID;
    }

    public String getNewMfaEmail() {
        return this.newMfaEmail;
    }

    public String getTerminalUUID() {
        return this.terminalUUID;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setMfaEmailChangeID(String str) {
        this.mfaEmailChangeID = str;
    }

    public void setNewMfaEmail(String str) {
        this.newMfaEmail = str;
    }

    public void setTerminalUUID(String str) {
        this.terminalUUID = str;
    }

    public GetNewMfaEmailCodeParams(String str, String str2, String str3, String str4, String str5) {
        this.newMfaEmail = str;
        this.appType = str2;
        this.mfaEmailChangeID = str3;
        this.terminalUUID = str4;
        this.locale = str5;
    }
}
