package com.tplink.iot.cloud.bean.thing.common;

import com.tplink.iot.cloud.bean.smart.common.RelatedSmartInfo;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ThingEventLog {
    private String eventId;
    private Integer logId;
    private String name;
    private Map<String, Object> params;
    private RelatedSmartInfo sourceSmart;
    private long timestamp;
    private List<RelatedSmartInfo> triggerSmartList;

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

    public RelatedSmartInfo getSourceSmart() {
        return this.sourceSmart;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public List<RelatedSmartInfo> getTriggerSmartList() {
        return this.triggerSmartList;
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

    public void setSourceSmart(RelatedSmartInfo relatedSmartInfo) {
        this.sourceSmart = relatedSmartInfo;
    }

    public void setTimestamp(long j11) {
        this.timestamp = j11;
    }

    public void setTriggerSmartList(List<RelatedSmartInfo> list) {
        this.triggerSmartList = list;
    }
}
