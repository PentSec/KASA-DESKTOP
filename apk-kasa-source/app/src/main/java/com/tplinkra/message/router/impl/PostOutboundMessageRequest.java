package com.tplinkra.message.router.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.message.router.model.MultiplePayloadsRouterMessage;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class PostOutboundMessageRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<MultiplePayloadsRouterMessage> f73300a;

    public static final class PostOutboundMessageRequestBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<MultiplePayloadsRouterMessage> f73301a;

        public PostOutboundMessageRequest a() {
            PostOutboundMessageRequest postOutboundMessageRequest = new PostOutboundMessageRequest();
            postOutboundMessageRequest.setMessages(this.f73301a);
            return postOutboundMessageRequest;
        }

        public PostOutboundMessageRequestBuilder b(List<MultiplePayloadsRouterMessage> list) {
            this.f73301a = list;
            return this;
        }

        private PostOutboundMessageRequestBuilder() {
        }
    }

    public static PostOutboundMessageRequestBuilder a() {
        return new PostOutboundMessageRequestBuilder();
    }

    public List<MultiplePayloadsRouterMessage> getMessages() {
        return this.f73300a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "postOutboundMessage";
    }

    public void setMessages(List<MultiplePayloadsRouterMessage> list) {
        this.f73300a = list;
    }
}
