package com.tplinkra.tplink.appserver.internal;

/* JADX INFO: renamed from: com.tplinkra.tplink.appserver.internal.$UserInfo, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
class C$UserInfo {
    private Long bindingTime;
    private String cloudUserName;
    private String nickname;
    private Integer role;

    C$UserInfo() {
    }

    public Long getBindingTime() {
        return this.bindingTime;
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public String getNickname() {
        return this.nickname;
    }

    public Integer getRole() {
        return this.role;
    }

    public void setBindingTime(Long l11) {
        this.bindingTime = l11;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setRole(Integer num) {
        this.role = num;
    }
}
