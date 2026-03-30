package com.tplinkra.iot.messagebroker.impl;

import com.tplinkra.iot.Service;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.events.SimpleEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class PostEventResponse extends Response {
    private List<Message> events;
    private List<Service> services;

    public PostEventResponse() {
        this.events = new ArrayList();
    }

    public static Builder builder() {
        return new Builder();
    }

    public List<Message> getEvents() {
        return this.events;
    }

    public List<Service> getServices() {
        return this.services;
    }

    public void setEvents(List<Message> list) {
        this.events = list;
    }

    public void setServices(List<Service> list) {
        this.services = list;
    }

    public static class Builder {
        private List<Message> events;

        public PostEventResponse build() {
            PostEventResponse postEventResponse = new PostEventResponse();
            postEventResponse.events = this.events;
            return postEventResponse;
        }

        public Builder event(Message message) {
            if (this.events == null) {
                this.events = new ArrayList();
            }
            this.events.add(message);
            return this;
        }

        public Builder events(List<Message> list) {
            if (this.events == null) {
                this.events = new ArrayList();
            }
            this.events.addAll(list);
            return this;
        }

        public Builder event(String str) {
            if (this.events == null) {
                this.events = new ArrayList();
            }
            this.events.add(Message.builder().event(SimpleEvent.builder().id(str).build()).build());
            return this;
        }
    }

    public PostEventResponse(List<Message> list) {
        this.events = list;
    }
}
