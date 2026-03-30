package com.tplinkra.iot.messagebroker.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.messagebroker.AbstractMessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public class SubscribeRequest extends Request {
    private String handler;
    private String handlerId;

    public String getHandler() {
        return this.handler;
    }

    public String getHandlerId() {
        return this.handlerId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractMessageBroker.subscribe;
    }

    public void setHandler(String str) {
        this.handler = str;
    }

    public void setHandlerId(String str) {
        this.handlerId = str;
    }
}
