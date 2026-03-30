package com.tplinkra.iot.messagebroker;

import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.AbstractRequestFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.events.JsonEventDataParser;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.EventData;
import com.tplinkra.iot.messagebroker.impl.PostEventRequest;
import com.tplinkra.iot.messagebroker.impl.PostEventResponse;
import com.tplinkra.iot.messagebroker.impl.PostMessageRequest;
import com.tplinkra.iot.messagebroker.impl.PostMessageResponse;
import com.tplinkra.iot.messagebroker.impl.SubscribeRequest;
import com.tplinkra.iot.messagebroker.impl.SubscribeResponse;
import com.tplinkra.iot.messagebroker.impl.UnsubscribeRequest;
import com.tplinkra.iot.messagebroker.impl.UnsubscribeResponse;
import com.tplinkra.iot.util.JsonIotRequestExtractor;

/* JADX INFO: loaded from: classes7.dex */
public class MessageBrokerRequestFactory extends AbstractRequestFactory {
    public MessageBrokerRequestFactory() {
        super(AbstractMessageBroker.MODULE);
    }

    @Override // com.tplinkra.iot.AbstractRequestFactory
    protected void initialize() {
        this.requestClzMap.put(AbstractMessageBroker.postEvent, PostEventRequest.class);
        this.responseClzMap.put(AbstractMessageBroker.postEvent, PostEventResponse.class);
        this.requestClzMap.put(AbstractMessageBroker.subscribe, SubscribeRequest.class);
        this.responseClzMap.put(AbstractMessageBroker.subscribe, SubscribeResponse.class);
        this.requestClzMap.put(AbstractMessageBroker.unsubscribe, UnsubscribeRequest.class);
        this.responseClzMap.put(AbstractMessageBroker.unsubscribe, UnsubscribeResponse.class);
        this.requestClzMap.put(AbstractMessageBroker.postMessage, PostMessageRequest.class);
        this.responseClzMap.put(AbstractMessageBroker.postMessage, PostMessageResponse.class);
    }

    @Override // com.tplinkra.iot.AbstractRequestFactory
    protected Request parseRequest(String str, j jVar, j jVar2) {
        j jVarF;
        j jVarF2;
        j jVarF3;
        if (!AbstractMessageBroker.postEvent.equalsIgnoreCase(str)) {
            return super.parseRequest(str, jVar, jVar2);
        }
        JsonIotRequestExtractor jsonIotRequestExtractor = new JsonIotRequestExtractor(jVar);
        j deviceContext = jsonIotRequestExtractor.getDeviceContext();
        DeviceContextImpl deviceContextImpl = deviceContext != null ? (DeviceContextImpl) Utils.B(deviceContext, DeviceContextImpl.class) : null;
        j userContext = jsonIotRequestExtractor.getUserContext();
        UserContext userContext2 = userContext != null ? (UserContext) Utils.B(userContext, UserContextImpl.class) : null;
        if (jVar2.v("data") && jVar2.v("parentEvent")) {
            jVarF = jVar2.y("data").f();
            jVarF3 = jVar2.y("parentEvent").f();
            jVarF2 = jVarF3 != null ? jVarF3.y("data").f() : null;
        } else {
            jVarF = jVar2.v("data") ? jVar2.y("data").f() : new j();
            jVarF2 = null;
            jVarF3 = null;
        }
        PostEventRequest postEventRequest = (PostEventRequest) Utils.B(jVar2, PostEventRequest.class);
        EventData eventData = new JsonEventDataParser(Message.builder().device(deviceContextImpl).user(userContext2).event(SimpleEvent.builder().name(postEventRequest.getName()).type(postEventRequest.getType()).timestamp(postEventRequest.getTimestamp()).build()).build(), jVarF).getEventData();
        String source = eventData != null ? eventData.getSource() : null;
        if (Utils.h0(postEventRequest.getSource()) && Utils.k0(source)) {
            postEventRequest.setSource(source);
        }
        postEventRequest.setData(eventData);
        if (jVarF3 != null && jVarF2 != null) {
            postEventRequest.setParentEvent(IOTRequest.builder().request((PostEventRequest) parseRequest(str, jVar, jVarF2)).build());
        }
        return postEventRequest;
    }
}
