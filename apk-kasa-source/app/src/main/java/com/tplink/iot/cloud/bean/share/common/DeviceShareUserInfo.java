package com.tplink.iot.cloud.bean.share.common;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareUserInfo {
    private long bindingTime;
    private String cloudUsername;
    private String nickname;
    private int role;

    public long getBindingTime() {
        return this.bindingTime;
    }

    public String getCloudUsername() {
        return this.cloudUsername;
    }

    public String getNickname() {
        return this.nickname;
    }

    public int getRole() {
        return this.role;
    }

    public void setBindingTime(long j11) {
        this.bindingTime = j11;
    }

    public void setCloudUsername(String str) {
        this.cloudUsername = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setRole(int i11) {
        this.role = i11;
    }
}
