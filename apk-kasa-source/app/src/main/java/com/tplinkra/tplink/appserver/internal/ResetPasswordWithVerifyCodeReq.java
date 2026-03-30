package com.tplinkra.tplink.appserver.internal;

/* JADX INFO: loaded from: classes7.dex */
class ResetPasswordWithVerifyCodeReq {
    private String cloudPassword;
    private String cloudUserName;
    private String verifyCode;

    ResetPasswordWithVerifyCodeReq() {
    }

    public String getCloudPassword() {
        return this.cloudPassword;
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public String getVerifyCode() {
        return this.verifyCode;
    }

    public void setCloudPassword(String str) {
        this.cloudPassword = str;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public void setVerifyCode(String str) {
        this.verifyCode = str;
    }
}
