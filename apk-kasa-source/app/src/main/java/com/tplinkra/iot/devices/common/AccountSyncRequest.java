package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.AbstractSmartDevice;

/* JADX INFO: loaded from: classes7.dex */
public class AccountSyncRequest extends Request {
    private Boolean newKlap;
    private String passwordMd5;
    private String passwordSha1;
    private String usernameMd5;
    private String usernameSha1;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartDevice.accountSync;
    }

    public Boolean getNewKlap() {
        return this.newKlap;
    }

    public String getPasswordMd5() {
        return this.passwordMd5;
    }

    public String getPasswordSha1() {
        return this.passwordSha1;
    }

    public String getUsernameMd5() {
        return this.usernameMd5;
    }

    public String getUsernameSha1() {
        return this.usernameSha1;
    }

    public void setNewKlap(Boolean bool) {
        this.newKlap = bool;
    }

    public void setPasswordMd5(String str) {
        this.passwordMd5 = str;
    }

    public void setPasswordSha1(String str) {
        this.passwordSha1 = str;
    }

    public void setUsernameMd5(String str) {
        this.usernameMd5 = str;
    }

    public void setUsernameSha1(String str) {
        this.usernameSha1 = str;
    }
}
