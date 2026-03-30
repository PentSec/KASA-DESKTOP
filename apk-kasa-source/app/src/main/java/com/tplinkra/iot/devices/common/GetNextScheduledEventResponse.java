package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetNextScheduledEventResponse<T> extends Response {
    NextAction<T> nextScheduledEvent;

    public NextAction<T> getNextScheduledEvent() {
        return this.nextScheduledEvent;
    }

    public void setNextScheduledEvent(NextAction<T> nextAction) {
        this.nextScheduledEvent = nextAction;
    }
}
