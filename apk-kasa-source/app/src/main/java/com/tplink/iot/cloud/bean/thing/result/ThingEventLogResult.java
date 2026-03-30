package com.tplink.iot.cloud.bean.thing.result;

import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThingEventLogResult {
    private List<ThingEventLog> events;

    public List<ThingEventLog> getEvents() {
        return this.events;
    }

    public void setEvents(List<ThingEventLog> list) {
        this.events = list;
    }
}
