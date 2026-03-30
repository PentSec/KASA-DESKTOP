package com.tplinkra.iot.messagebroker.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.events.Message;

/* JADX INFO: loaded from: classes7.dex */
public class PostMessageResponse extends Response {
    private Message message;

    public Message getMessage() {
        return this.message;
    }

    public void setMessage(Message message) {
        this.message = message;
    }
}
