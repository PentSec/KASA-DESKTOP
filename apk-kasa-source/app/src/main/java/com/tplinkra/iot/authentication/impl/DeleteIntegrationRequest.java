package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteIntegrationRequest extends Request {
    private String integrationId;

    public String getIntegrationId() {
        return this.integrationId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.deleteIntegration;
    }

    public void setIntegrationId(String str) {
        this.integrationId = str;
    }
}
