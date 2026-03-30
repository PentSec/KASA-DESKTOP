package com.tplinkra.router.iotrouter.scenes.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.router.iotrouter.common.SoapMessage;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GetSoapMessageResponse extends Response {
    private List<SoapMessage> messages;

    public List<SoapMessage> getMessages() {
        return this.messages;
    }

    public void setMessages(List<SoapMessage> list) {
        this.messages = list;
    }
}
