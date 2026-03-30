package com.tplinkra.iot.messagebroker.impl;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.EventData;
import com.tplinkra.iot.messagebroker.AbstractMessageBroker;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes7.dex */
public class PostEventRequest<T extends EventData> extends Request {
    private T data;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72935id;
    private String name;
    private IOTRequest<PostEventRequest> parentEvent;
    private String source;
    private Long timestamp;
    private Boolean timestampOverride;
    private String type;

    public static final class PostEventRequestDeserializer implements g<PostEventRequest> {
        private static final Gson gson = new Gson();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public PostEventRequest deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            j jVarF = hVar.f();
            j jVarF2 = jVarF.v("data") ? jVarF.y("data").f() : null;
            PostEventRequest postEventRequest = (PostEventRequest) gson.g(jVarF, PostEventRequest.class);
            if (postEventRequest != null && jVarF2 != null && Utils.h0(postEventRequest.getSource()) && jVarF2.v("source")) {
                postEventRequest.setSource(Utils.W(jVarF2, "source"));
            }
            return postEventRequest;
        }
    }

    public PostEventRequest() {
    }

    public static <T extends EventData> PostEventRequest<T> build(Message message) {
        PostEventRequest<T> postEventRequest = new PostEventRequest<>();
        postEventRequest.setName(message.extractor().getEventName());
        postEventRequest.setType(message.extractor().getType());
        postEventRequest.setData(message.getEvent().getData());
        postEventRequest.setTimestamp(message.extractor().getTimestamp());
        postEventRequest.setId(message.extractor().getEventId());
        postEventRequest.setSource(message.extractor().getSource());
        if (message.getEvent().getParentEvent() != null) {
            postEventRequest.setParentEvent(toRequest(message.extractor().getParentEvent()));
        }
        return postEventRequest;
    }

    public static IOTRequest<PostEventRequest> toRequest(Message message) {
        return IOTRequest.builder().request(build(message)).build();
    }

    public T getData() {
        return this.data;
    }

    public String getId() {
        return this.f72935id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractMessageBroker.postEvent;
    }

    public String getName() {
        return this.name;
    }

    public IOTRequest<PostEventRequest> getParentEvent() {
        return this.parentEvent;
    }

    public String getSource() {
        return this.source;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public Boolean getTimestampOverride() {
        return this.timestampOverride;
    }

    public String getType() {
        return this.type;
    }

    public void setData(T t11) {
        this.data = t11;
    }

    public void setId(String str) {
        this.f72935id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParentEvent(IOTRequest<PostEventRequest> iOTRequest) {
        this.parentEvent = iOTRequest;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setTimestamp(Long l11) {
        this.timestamp = l11;
    }

    public void setTimestampOverride(Boolean bool) {
        this.timestampOverride = bool;
    }

    public void setType(String str) {
        this.type = str;
    }

    public Message toMessage() {
        return Message.builder().event(SimpleEvent.builder().name(getName()).id(getId()).type(getType()).timestamp(getTimestamp()).source(getSource()).data(getData()).parentEvent(toMessage(getParentEvent())).build()).build();
    }

    public PostEventRequest(EventConstants.EventMeta eventMeta, T t11) {
        this(eventMeta, t11, null, null);
    }

    public PostEventRequest(EventConstants.EventMeta eventMeta, T t11, String str) {
        this(eventMeta, t11, str, null);
    }

    public PostEventRequest(EventConstants.EventMeta eventMeta, T t11, String str, IOTRequest<PostEventRequest> iOTRequest) {
        this.f72935id = Utils.G();
        this.type = eventMeta.type();
        this.name = eventMeta.name();
        this.data = t11;
        this.timestamp = Long.valueOf(System.currentTimeMillis());
        this.timestampOverride = Boolean.FALSE;
        this.source = str;
        if (t11 != null && Utils.h0(str) && Utils.k0(t11.getSource())) {
            this.source = t11.getSource();
        }
        this.parentEvent = iOTRequest;
    }

    public Message toMessage(IOTRequest<PostEventRequest> iOTRequest) {
        PostEventRequest postEventRequest;
        if (iOTRequest == null || (postEventRequest = (PostEventRequest) iOTRequest.getData()) == null) {
            return null;
        }
        return Message.builder().event(SimpleEvent.builder().name(postEventRequest.getName()).id(postEventRequest.getId()).type(postEventRequest.getType()).timestamp(postEventRequest.getTimestamp()).source(postEventRequest.getSource()).data(postEventRequest.getData()).build()).build();
    }
}
