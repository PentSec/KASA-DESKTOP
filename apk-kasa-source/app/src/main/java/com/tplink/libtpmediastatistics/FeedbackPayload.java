package com.tplink.libtpmediastatistics;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class FeedbackPayload {
    private Map<String, Object> data = new HashMap();
    private String type;
    private String version;

    public void addData(String key, Object mObject) {
        this.data.put(key, mObject);
    }

    public Map<String, Object> getData() {
        return this.data;
    }

    public String getType() {
        return this.type;
    }

    public String getVersion() {
        return this.version;
    }

    public void setData(Map<String, Object> data) {
        this.data = data;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String toString() {
        return MediaJsonUtils.toJSON(this);
    }
}
