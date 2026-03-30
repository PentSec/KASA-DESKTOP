package com.tplinkra.message.router.outbound;

import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.message.router.impl.DispatchOutboundMessageRequest;
import com.tplinkra.message.router.impl.DispatchOutboundMessageResponse;
import com.tplinkra.message.router.impl.PostOutboundMessageRequest;
import com.tplinkra.message.router.impl.PostOutboundMessageResponse;
import com.tplinkra.message.router.impl.SyncRequest;
import com.tplinkra.message.router.impl.SyncResponse;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractOutboundMessageRouter extends Base implements OutboundMessageRouter {
    public IOTResponse<DispatchOutboundMessageResponse> d(IOTRequest<DispatchOutboundMessageRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<PostOutboundMessageResponse> e(IOTRequest<PostOutboundMessageRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SyncResponse> f(IOTRequest<SyncRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "outbound-message-router";
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "postOutboundMessage":
                return e(iOTRequest);
            case "sync":
                return f(iOTRequest);
            case "dispatchOutboundMessage":
                return d(iOTRequest);
            default:
                return null;
        }
    }
}
