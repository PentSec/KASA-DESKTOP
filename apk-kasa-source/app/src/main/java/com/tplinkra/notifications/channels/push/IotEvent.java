package com.tplinkra.notifications.channels.push;

import com.google.gson.j;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.events.SimpleEvent;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class IotEvent<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f73463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IOTRequest f73464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f73465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Long f73466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f73467g;

    public static class Builder<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f73468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f73469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T f73470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private IOTRequest f73471d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f73472e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f73473f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f73474g;

        public IotEvent<T> a() {
            if (this.f73472e == null) {
                c(Utils.G());
            }
            if (this.f73473f == null) {
                f(Long.valueOf(System.currentTimeMillis()));
            }
            IotEvent<T> iotEvent = new IotEvent<>();
            iotEvent.setId(this.f73472e);
            iotEvent.setType(this.f73468a);
            iotEvent.setName(this.f73469b);
            iotEvent.setData(this.f73470c);
            iotEvent.setServiceContext(this.f73471d);
            iotEvent.setVersion(this.f73474g);
            iotEvent.setTimestamp(this.f73473f);
            return iotEvent;
        }

        public Builder<T> b(T t11) {
            this.f73470c = t11;
            return this;
        }

        public Builder<T> c(String str) {
            this.f73472e = str;
            return this;
        }

        public Builder<T> d(String str) {
            this.f73469b = str;
            return this;
        }

        public Builder<T> e(IOTRequest iOTRequest) {
            this.f73471d = iOTRequest;
            return this;
        }

        public Builder<T> f(Long l11) {
            this.f73473f = l11;
            return this;
        }

        public Builder<T> g(String str) {
            this.f73468a = str;
            return this;
        }
    }

    public IotEvent() {
    }

    public static <T> Builder<T> a() {
        return new Builder<>();
    }

    public static IotEvent c(Message message) {
        SimpleEvent event = message.getEvent();
        j jVarQ = JsonUtils.q(event.getData());
        DeviceContextImpl device = message.getDevice();
        return a().c(event.getId()).d(event.getName()).g(event.getType()).f(event.getTimestamp()).b(jVarQ).e(new IOTRequest(new IOTContextImpl(message.getUser(), device))).a();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public IotEvent<T> clone() {
        IotEvent<T> iotEvent = new IotEvent<>(getType(), getName(), getData(), new IOTRequest(getServiceContext().getIotContext().m130clone()));
        iotEvent.f73465e = getId();
        iotEvent.f73466f = getTimestamp();
        return iotEvent;
    }

    public boolean equals(Object obj) {
        if (obj instanceof IotEvent) {
            return this.f73465e.equals(((IotEvent) obj).getId());
        }
        return false;
    }

    public T getData() {
        return this.f73463c;
    }

    public EventType getEventType() {
        return EventType.get(this.f73461a, this.f73462b);
    }

    public String getId() {
        return this.f73465e;
    }

    public String getName() {
        return this.f73462b;
    }

    public IOTRequest getServiceContext() {
        return this.f73464d;
    }

    public Long getTimestamp() {
        return this.f73466f;
    }

    public String getType() {
        return this.f73461a;
    }

    public Integer getVersion() {
        return this.f73467g;
    }

    public void setData(T t11) {
        this.f73463c = t11;
    }

    public void setId(String str) {
        this.f73465e = str;
    }

    public void setName(String str) {
        this.f73462b = str;
    }

    public void setServiceContext(IOTRequest iOTRequest) {
        this.f73464d = iOTRequest;
    }

    public void setTimestamp(Long l11) {
        this.f73466f = l11;
    }

    public void setType(String str) {
        this.f73461a = str;
    }

    public void setVersion(Integer num) {
        this.f73467g = num;
    }

    public IotEvent(String str, String str2, T t11, IOTRequest iOTRequest) {
        this.f73461a = str;
        this.f73462b = str2;
        this.f73463c = t11;
        this.f73464d = iOTRequest;
        this.f73465e = Utils.G();
        this.f73466f = Long.valueOf(System.currentTimeMillis());
    }
}
