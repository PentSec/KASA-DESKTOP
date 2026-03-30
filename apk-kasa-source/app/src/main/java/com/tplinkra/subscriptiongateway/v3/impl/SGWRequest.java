package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SGWRequest extends Request {
    private Boolean isMock;

    public Boolean getMock() {
        return this.isMock;
    }

    public void setMock(Boolean bool) {
        this.isMock = bool;
    }
}
