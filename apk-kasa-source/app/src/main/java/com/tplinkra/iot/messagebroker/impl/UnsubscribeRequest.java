package com.tplinkra.iot.messagebroker.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.messagebroker.AbstractMessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public class UnsubscribeRequest extends Request {
    String handlerId;

    public String getHandlerId() {
        return this.handlerId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractMessageBroker.unsubscribe;
    }

    public void setHandlerId(String str) {
        this.handlerId = str;
    }
}
