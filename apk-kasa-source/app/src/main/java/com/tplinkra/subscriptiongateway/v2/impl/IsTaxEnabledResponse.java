package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class IsTaxEnabledResponse extends Response {
    private Boolean isEnabled;

    public Boolean getEnabled() {
        return this.isEnabled;
    }

    public void setEnabled(Boolean bool) {
        this.isEnabled = bool;
    }
}
