package com.tplink.iot.cloud.bean.thing.common;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThingEventMessage {
    private List<ThingEventData> events;
    private String region;
    private String thingName;

    public List<ThingEventData> getEvents() {
        return this.events;
    }

    public String getRegion() {
        return this.region;
    }

    public String getThingName() {
        return this.thingName;
    }

    public void setEvents(List<ThingEventData> list) {
        this.events = list;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setThingName(String str) {
        this.thingName = str;
    }
}
