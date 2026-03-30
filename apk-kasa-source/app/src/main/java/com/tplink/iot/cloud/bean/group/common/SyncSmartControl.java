package com.tplink.iot.cloud.bean.group.common;

/* JADX INFO: loaded from: classes4.dex */
public class SyncSmartControl {
    private String lastSyncThingName;
    private Long lastSyncTimestamp;

    public SyncSmartControl() {
    }

    public String getLastSyncThingName() {
        return this.lastSyncThingName;
    }

    public Long getLastSyncTimestamp() {
        return this.lastSyncTimestamp;
    }

    public void setLastSyncThingName(String str) {
        this.lastSyncThingName = str;
    }

    public void setLastSyncTimestamp(Long l11) {
        this.lastSyncTimestamp = l11;
    }

    public SyncSmartControl(String str, Long l11) {
        this.lastSyncThingName = str;
        this.lastSyncTimestamp = l11;
    }
}
