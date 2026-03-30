package com.tplink.iot.cloud.bean.thing.result;

import com.google.gson.h;

/* JADX INFO: loaded from: classes4.dex */
public class ThingHistoryDataResult {
    private h data;
    private long timestamp;

    public h getData() {
        return this.data;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setData(h hVar) {
        this.data = hVar;
    }

    public void setTimestamp(long j11) {
        this.timestamp = j11;
    }
}
