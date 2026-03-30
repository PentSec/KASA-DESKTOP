package com.tplinkra.iot.messagebroker;

import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.Base;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.impl.PostDBChangeRequest;
import com.tplinkra.iot.messagebroker.impl.PostDBChangeResponse;
import com.tplinkra.iot.messagebroker.impl.PostEventRequest;
import com.tplinkra.iot.messagebroker.impl.PostEventResponse;
import com.tplinkra.iot.messagebroker.impl.SubscribeRequest;
import com.tplinkra.iot.messagebroker.impl.SubscribeResponse;
import com.tplinkra.iot.messagebroker.impl.UnsubscribeRequest;
import com.tplinkra.iot.messagebroker.impl.UnsubscribeResponse;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractMessageBroker extends Base implements MessageBroker {
    public static final String MODULE = "messagebroker";
    public static final String postDBChange = "postDBChange";
    public static final String postEvent = "postEvent";
    public static final String postMessage = "postMessage";
    public static final String subscribe = "subscribe";
    public static final String unsubscribe = "unsubscribe";

    public AbstractMessageBroker(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new MessageBrokerRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public IOTResponse<PostDBChangeResponse> postDBChange(IOTRequest<PostDBChangeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public IOTResponse<PostEventResponse> postEvent(IOTRequest<PostEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public void subscribe(AbstractMessageHandler abstractMessageHandler) {
        throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), "Not implemented");
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public void unsubscribe(AbstractMessageHandler abstractMessageHandler) {
        throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), "Not implemented");
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "postDBChange":
                return postDBChange(iOTRequest);
            case "subscribe":
                return subscribe((IOTRequest<SubscribeRequest>) iOTRequest);
            case "unsubscribe":
                return unsubscribe((IOTRequest<UnsubscribeRequest>) iOTRequest);
            case "postEvent":
                return postEvent(iOTRequest);
            default:
                return null;
        }
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public void postDBChange(IOTRequest<PostDBChangeRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public IOTResponse<SubscribeResponse> subscribe(IOTRequest<SubscribeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public IOTResponse<UnsubscribeResponse> unsubscribe(IOTRequest<UnsubscribeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
