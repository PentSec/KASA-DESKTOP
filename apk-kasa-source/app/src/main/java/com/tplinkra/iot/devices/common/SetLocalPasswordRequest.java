package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class SetLocalPasswordRequest extends Request {
    private Integer cipherType;
    private String securedPassword;

    public Integer getCipherType() {
        return this.cipherType;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "setLocalPassword";
    }

    public String getSecuredPassword() {
        return this.securedPassword;
    }

    public void setCipherType(Integer num) {
        this.cipherType = num;
    }

    public void setSecuredPassword(String str) {
        this.securedPassword = str;
    }
}
