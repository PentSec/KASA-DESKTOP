package com.tplinkra.message.router.inbound;

import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.message.router.impl.DispatchInboundMessageRequest;
import com.tplinkra.message.router.impl.DispatchInboundMessageResponse;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractInboundMessageRouter extends Base implements InboundMessageRouter {
    public IOTResponse<DispatchInboundMessageResponse> d(IOTRequest<DispatchInboundMessageRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "inbound-message-router";
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        if (method.equals("dispatchInboundMessage")) {
            return d(iOTRequest);
        }
        return null;
    }
}
