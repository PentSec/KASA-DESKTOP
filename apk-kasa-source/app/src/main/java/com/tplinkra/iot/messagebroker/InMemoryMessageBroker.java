package com.tplinkra.iot.messagebroker;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.service.Service;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.messagebroker.impl.PostDBChangeRequest;
import com.tplinkra.iot.messagebroker.impl.PostDBChangeResponse;
import com.tplinkra.iot.messagebroker.impl.PostEventRequest;
import com.tplinkra.iot.messagebroker.impl.PostEventResponse;
import com.tplinkra.iot.messagebroker.impl.SubscribeRequest;
import com.tplinkra.iot.messagebroker.impl.SubscribeResponse;
import com.tplinkra.iot.messagebroker.impl.UnsubscribeRequest;
import com.tplinkra.iot.messagebroker.impl.UnsubscribeResponse;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.response.ResponseHandler;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import w3.b;
import w3.e;

/* JADX INFO: loaded from: classes7.dex */
public class InMemoryMessageBroker implements MessageBroker, Service {
    private static final SDKLogger logger = SDKLogger.v(InMemoryMessageBroker.class);
    private static Map<String, AbstractMessageHandler> handlers = new ConcurrentHashMap();
    private ExecutorService executorService = ExecutorFactory.c("iot.messagebroker.inmemory");
    private e eventBus = new b(this.executorService);

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public IOTResponse<PostDBChangeResponse> postDBChange(IOTRequest<PostDBChangeRequest> iOTRequest) {
        return null;
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public IOTResponse<PostEventResponse> postEvent(IOTRequest<PostEventRequest> iOTRequest) {
        try {
            PostEventRequest postEventRequest = (PostEventRequest) iOTRequest.getData();
            Message messageBuild = Message.builder().event(SimpleEvent.builder().id(Utils.G()).timestamp(Long.valueOf(postEventRequest.getTimestamp() != null ? postEventRequest.getTimestamp().longValue() : System.currentTimeMillis())).name(postEventRequest.getName()).type(postEventRequest.getType()).data(postEventRequest.getData()).build()).user(IOTUtils.H(iOTRequest)).device(IOTUtils.t(iOTRequest)).build();
            this.eventBus.d(messageBuild);
            PostEventResponse postEventResponse = new PostEventResponse();
            ArrayList arrayList = new ArrayList();
            postEventResponse.setEvents(arrayList);
            arrayList.add(messageBuild);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, postEventResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    public void shutdown() {
        ExecutorService executorService = this.executorService;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public void subscribe(AbstractMessageHandler abstractMessageHandler) {
        this.eventBus.e(abstractMessageHandler);
        handlers.put(abstractMessageHandler.getId(), abstractMessageHandler);
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public void unsubscribe(AbstractMessageHandler abstractMessageHandler) {
        if (handlers.containsKey(abstractMessageHandler.getId())) {
            this.eventBus.f(abstractMessageHandler);
            handlers.remove(abstractMessageHandler.getId());
        }
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public void postDBChange(IOTRequest<PostDBChangeRequest> iOTRequest, ResponseHandler responseHandler) {
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public IOTResponse<SubscribeResponse> subscribe(IOTRequest<SubscribeRequest> iOTRequest) {
        try {
            SubscribeRequest subscribeRequest = (SubscribeRequest) iOTRequest.getData();
            String handlerId = subscribeRequest.getHandlerId();
            String handler = subscribeRequest.getHandler();
            if (handlers.get(handlerId) == null) {
                AbstractMessageHandler abstractMessageHandler = (AbstractMessageHandler) IOTUtils.x(handler);
                handlers.put(handlerId, abstractMessageHandler);
                this.eventBus.e(abstractMessageHandler);
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SubscribeResponse());
            }
            throw new GeneralException("duplicate handler");
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.messagebroker.MessageBroker
    public IOTResponse<UnsubscribeResponse> unsubscribe(IOTRequest<UnsubscribeRequest> iOTRequest) {
        AbstractMessageHandler abstractMessageHandlerRemove;
        try {
            String handlerId = ((UnsubscribeRequest) iOTRequest.getData()).getHandlerId();
            if (Utils.h0(handlerId) && (abstractMessageHandlerRemove = handlers.remove(handlerId)) != null) {
                this.eventBus.f(abstractMessageHandlerRemove);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new UnsubscribeResponse());
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }
}
