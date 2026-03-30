package com.tplink.iot.cloud.bean.cloudvideo.params;

/* JADX INFO: loaded from: classes4.dex */
public class ModifySharePasswordParam {
    private String password;
    private String sharingId;

    public ModifySharePasswordParam(String str, String str2) {
        this.sharingId = str;
        this.password = str2;
    }

    public String getPassword() {
        return this.password;
    }

    public String getSharingId() {
        return this.sharingId;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setSharingId(String str) {
        this.sharingId = str;
    }
}
