package com.tplink.cloud.bean.account.params;

/* JADX INFO: loaded from: classes3.dex */
public class ModifyCloudPasswordParams {
    private String cloudUserName;
    private String locale;
    private String newCloudPassword;
    private String oldCloudPassword;

    public ModifyCloudPasswordParams() {
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public String getLocale() {
        return this.locale;
    }

    public String getNewCloudPassword() {
        return this.newCloudPassword;
    }

    public String getOldCloudPassword() {
        return this.oldCloudPassword;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setNewCloudPassword(String str) {
        this.newCloudPassword = str;
    }

    public void setOldCloudPassword(String str) {
        this.oldCloudPassword = str;
    }

    public ModifyCloudPasswordParams(String str, String str2, String str3) {
        this.cloudUserName = str;
        this.oldCloudPassword = str2;
        this.newCloudPassword = str3;
    }

    public ModifyCloudPasswordParams(String str, String str2, String str3, String str4) {
        this.cloudUserName = str;
        this.oldCloudPassword = str2;
        this.newCloudPassword = str3;
        this.locale = str4;
    }
}
