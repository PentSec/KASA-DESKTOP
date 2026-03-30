package com.tplinkra.message.router.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.message.router.model.SinglePayloadRouterMessage;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DispatchOutboundMessageRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<SinglePayloadRouterMessage> f73299a;

    public static final class DispatchOutboundMessageRequestBuilder {
        private DispatchOutboundMessageRequestBuilder() {
        }
    }

    public List<SinglePayloadRouterMessage> getMessages() {
        return this.f73299a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "dispatchOutboundMessage";
    }

    public void setMessages(List<SinglePayloadRouterMessage> list) {
        this.f73299a = list;
    }
}
