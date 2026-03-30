package com.tplinkra.message.router.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.message.router.model.SinglePayloadRouterMessage;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DispatchInboundMessageRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<SinglePayloadRouterMessage> f73298a;

    public static final class DispatchInboundMessageRequestBuilder {
        private DispatchInboundMessageRequestBuilder() {
        }
    }

    public List<SinglePayloadRouterMessage> getMessages() {
        return this.f73298a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "dispatchInboundMessage";
    }

    public void setMessages(List<SinglePayloadRouterMessage> list) {
        this.f73298a = list;
    }
}
