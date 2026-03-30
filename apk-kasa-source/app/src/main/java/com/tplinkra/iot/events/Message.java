package com.tplinkra.iot.events;

import com.google.gson.j;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.qa.TestContext;

/* JADX INFO: loaded from: classes7.dex */
public class Message {
    private DeviceContextImpl device;
    private SimpleEvent event;
    private transient MessageExtractor extractor = new MessageExtractor(this);

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72893id;
    private TestContext test;
    private UserContextImpl user;

    public static final class Builder {
        private DeviceContextImpl device;
        private SimpleEvent event;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f72894id;
        private j j_eventData;
        private TestContext test;
        private UserContextImpl user;

        public static Builder aMessage() {
            return new Builder();
        }

        public Message build() {
            j jVar;
            Message message = new Message();
            message.setId(this.f72894id);
            message.setUser(this.user);
            message.setDevice(this.device);
            message.setEvent(this.event);
            message.setTest(this.test);
            if (this.event != null && (jVar = this.j_eventData) != null) {
                this.event.setData(new JsonEventDataParser(message, jVar).getEventData());
            }
            return message;
        }

        public Builder device(DeviceContext deviceContext) {
            this.device = (DeviceContextImpl) deviceContext;
            return this;
        }

        public Builder event(SimpleEvent simpleEvent) {
            this.event = simpleEvent;
            this.f72894id = simpleEvent.getId();
            return this;
        }

        public Builder eventData(j jVar) {
            this.j_eventData = jVar;
            return this;
        }

        public Builder test(TestContext testContext) {
            this.test = testContext;
            return this;
        }

        public Builder user(UserContext userContext) {
            this.user = (UserContextImpl) userContext;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public MessageExtractor extractor() {
        return this.extractor;
    }

    public DeviceContextImpl getDevice() {
        return this.device;
    }

    public SimpleEvent getEvent() {
        return this.event;
    }

    public String getId() {
        return this.f72893id;
    }

    public TestContext getTest() {
        return this.test;
    }

    public UserContextImpl getUser() {
        return this.user;
    }

    public void setDevice(DeviceContextImpl deviceContextImpl) {
        this.device = deviceContextImpl;
    }

    public void setEvent(SimpleEvent simpleEvent) {
        if (simpleEvent != null) {
            this.event = simpleEvent;
            this.f72893id = simpleEvent.getId();
        }
    }

    public void setId(String str) {
        this.f72893id = str;
    }

    public void setTest(TestContext testContext) {
        this.test = testContext;
    }

    public void setUser(UserContextImpl userContextImpl) {
        this.user = userContextImpl;
    }
}
