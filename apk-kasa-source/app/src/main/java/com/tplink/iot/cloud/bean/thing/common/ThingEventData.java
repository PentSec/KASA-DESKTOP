package com.tplink.iot.cloud.bean.thing.common;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ThingEventData {
    private String eventId;
    private Integer logId;
    private String name;
    private Map<String, Object> params;
    private String source;
    private String subThingName;
    private long timestamp;

    public String getEventId() {
        return this.eventId;
    }

    public Integer getLogId() {
        return this.logId;
    }

    public String getName() {
        return this.name;
    }

    public Map<String, Object> getParams() {
        return this.params;
    }

    public String getSource() {
        return this.source;
    }

    public String getSubThingName() {
        return this.subThingName;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public void setLogId(Integer num) {
        this.logId = num;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParams(Map<String, Object> map) {
        this.params = map;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setSubThingName(String str) {
        this.subThingName = str;
    }

    public void setTimestamp(long j11) {
        this.timestamp = j11;
    }
}
