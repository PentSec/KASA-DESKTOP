package com.tplink.cloud.bean.account.result;

/* JADX INFO: loaded from: classes3.dex */
public class CloudUserResult {
    private String accountId;
    private String avatarUrl;
    private String countryCode;
    private String email;
    private String mobile;
    private String nickname;
    private String regTime;
    private int riskDetected;
    private String username;

    public String getAccountId() {
        return this.accountId;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getEmail() {
        return this.email;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getRegTime() {
        return this.regTime;
    }

    public int getRiskDetected() {
        return this.riskDetected;
    }

    public String getUsername() {
        return this.username;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setRegTime(String str) {
        this.regTime = str;
    }

    public void setRiskDetected(int i11) {
        this.riskDetected = i11;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
