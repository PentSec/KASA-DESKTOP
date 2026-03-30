package com.tplinkra.tplink.appserver.impl;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class LoginResponse extends AppServerResponse {
    private String MFAProcessId;
    private String accountId;
    private String appServerUrl;
    private String email;
    private Integer errorCode;
    private Integer failedAttempts;
    private Integer lockedMinutes;
    private String nickname;
    private String phone;
    private String refreshToken;
    private String regTime;
    private String regionCode;
    private Integer remainAttempts;
    private List<Integer> supportedMFATypes;
    private String token;
    private String username;

    public String getAccountId() {
        return this.accountId;
    }

    public String getAppServerUrl() {
        return this.appServerUrl;
    }

    public String getEmail() {
        return this.email;
    }

    public Integer getErrorCode() {
        return this.errorCode;
    }

    public Integer getFailedAttempts() {
        return this.failedAttempts;
    }

    public Integer getLockedMinutes() {
        return this.lockedMinutes;
    }

    public String getMFAProcessId() {
        return this.MFAProcessId;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public String getRegTime() {
        return this.regTime;
    }

    public String getRegionCode() {
        return this.regionCode;
    }

    public Integer getRemainAttempts() {
        return this.remainAttempts;
    }

    public List<Integer> getSupportedMFATypes() {
        return this.supportedMFATypes;
    }

    public String getToken() {
        return this.token;
    }

    public String getUsername() {
        return this.username;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAppServerUrl(String str) {
        this.appServerUrl = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setErrorCode(Integer num) {
        this.errorCode = num;
    }

    public void setFailedAttempts(Integer num) {
        this.failedAttempts = num;
    }

    public void setLockedMinutes(Integer num) {
        this.lockedMinutes = num;
    }

    public void setMFAProcessId(String str) {
        this.MFAProcessId = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public void setRegTime(String str) {
        this.regTime = str;
    }

    public void setRegionCode(String str) {
        this.regionCode = str;
    }

    public void setRemainAttempts(Integer num) {
        this.remainAttempts = num;
    }

    public void setSupportedMFATypes(List<Integer> list) {
        this.supportedMFATypes = list;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
