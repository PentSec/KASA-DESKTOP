package com.tplinkra.tplink.appserver.impl;

import com.tplinkra.common.pii.PII;

/* JADX INFO: loaded from: classes7.dex */
public class GetCloudAccountStatusRequest extends AppServerRequest {

    @PII
    private String email;

    public String getEmail() {
        return this.email;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "getCloudAccountStatus";
    }

    public void setEmail(String str) {
        this.email = str;
    }
}
