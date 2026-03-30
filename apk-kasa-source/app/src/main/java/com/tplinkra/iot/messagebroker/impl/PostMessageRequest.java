package com.tplinkra.iot.messagebroker.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.messagebroker.AbstractMessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public class PostMessageRequest extends Request {
    private Message message;

    public Message getMessage() {
        return this.message;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractMessageBroker.postMessage;
    }

    public void setMessage(Message message) {
        this.message = message;
    }
}
