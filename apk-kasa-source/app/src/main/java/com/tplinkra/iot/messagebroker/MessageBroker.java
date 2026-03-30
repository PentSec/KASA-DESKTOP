package com.tplinkra.iot.messagebroker;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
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
public interface MessageBroker {
    IOTResponse<PostDBChangeResponse> postDBChange(IOTRequest<PostDBChangeRequest> iOTRequest);

    void postDBChange(IOTRequest<PostDBChangeRequest> iOTRequest, ResponseHandler responseHandler);

    IOTResponse<PostEventResponse> postEvent(IOTRequest<PostEventRequest> iOTRequest);

    IOTResponse<SubscribeResponse> subscribe(IOTRequest<SubscribeRequest> iOTRequest);

    void subscribe(AbstractMessageHandler abstractMessageHandler);

    IOTResponse<UnsubscribeResponse> unsubscribe(IOTRequest<UnsubscribeRequest> iOTRequest);

    void unsubscribe(AbstractMessageHandler abstractMessageHandler);
}
