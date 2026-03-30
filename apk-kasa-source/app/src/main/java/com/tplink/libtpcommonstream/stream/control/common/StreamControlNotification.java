package com.tplink.libtpcommonstream.stream.control.common;

import z3.a;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StreamControlNotification<T> {

    @c("event_type")
    private String eventType;

    @a(deserialize = false, serialize = false)
    private T result;

    public StreamControlNotification() {
    }

    public String getEventType() {
        return this.eventType;
    }

    public T getResult() {
        return this.result;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public void setResult(T result) {
        this.result = result;
    }

    public StreamControlNotification(String eventType, T result) {
        this.eventType = eventType;
        this.result = result;
    }
}
