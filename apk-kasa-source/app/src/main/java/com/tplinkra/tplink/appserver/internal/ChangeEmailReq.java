package com.tplinkra.tplink.appserver.internal;

/* JADX INFO: loaded from: classes7.dex */
class ChangeEmailReq {
    private String cloudPassword;
    private String cloudUserName;
    private String newEmail;

    ChangeEmailReq() {
    }

    public String getCloudPassword() {
        return this.cloudPassword;
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public String getNewEmail() {
        return this.newEmail;
    }

    public void setCloudPassword(String str) {
        this.cloudPassword = str;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public void setNewEmail(String str) {
        this.newEmail = str;
    }
}
