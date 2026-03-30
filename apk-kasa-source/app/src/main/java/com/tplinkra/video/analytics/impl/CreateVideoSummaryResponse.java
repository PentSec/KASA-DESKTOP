package com.tplinkra.video.analytics.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.events.SimpleEvent;

/* JADX INFO: loaded from: classes7.dex */
public class CreateVideoSummaryResponse extends Response {
    private SimpleEvent event;

    public SimpleEvent getEvent() {
        return this.event;
    }

    public void setEvent(SimpleEvent simpleEvent) {
        this.event = simpleEvent;
    }
}
