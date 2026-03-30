package com.tplink.iot.cloud.bean.smart.common;

/* JADX INFO: loaded from: classes4.dex */
public class TerminalEvent {
    private String eventId;
    private String name;
    private TerminalEventParams params;
    private String source;
    private long timestamp;
    private int version = 1;

    public String getEventId() {
        return this.eventId;
    }

    public String getName() {
        return this.name;
    }

    public TerminalEventParams getParams() {
        return this.params;
    }

    public String getSource() {
        return this.source;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getVersion() {
        return this.version;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParams(TerminalEventParams terminalEventParams) {
        this.params = terminalEventParams;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setTimestamp(long j11) {
        this.timestamp = j11;
    }

    public void setVersion(int i11) {
        this.version = i11;
    }
}
