package com.tplink.cloud.bean.account.result;

import com.tplink.cloud.bean.common.CloudBusinessResult;

/* JADX INFO: loaded from: classes3.dex */
public class CheckPasswordV2Result extends CloudBusinessResult {
    private String accountId;
    private String email;
    private int failedAttempts;
    private int lockedMinutes;
    private int remainAttempts;

    public String getAccountId() {
        return this.accountId;
    }

    public String getEmail() {
        return this.email;
    }

    public int getFailedAttempts() {
        return this.failedAttempts;
    }

    public int getLockedMinutes() {
        return this.lockedMinutes;
    }

    public int getRemainAttempts() {
        return this.remainAttempts;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setFailedAttempts(int i11) {
        this.failedAttempts = i11;
    }

    public void setLockedMinutes(int i11) {
        this.lockedMinutes = i11;
    }

    public void setRemainAttempts(int i11) {
        this.remainAttempts = i11;
    }
}
