package com.tplink.iot.cloud.bean.thing.common;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ThingShadowMetadata {
    private Map<String, TimestampMetaData> desired;
    private Map<String, TimestampMetaData> reported;

    public Map<String, TimestampMetaData> getDesired() {
        return this.desired;
    }

    public Map<String, TimestampMetaData> getReported() {
        return this.reported;
    }

    public void setDesired(Map<String, TimestampMetaData> map) {
        this.desired = map;
    }

    public void setReported(Map<String, TimestampMetaData> map) {
        this.reported = map;
    }
}
