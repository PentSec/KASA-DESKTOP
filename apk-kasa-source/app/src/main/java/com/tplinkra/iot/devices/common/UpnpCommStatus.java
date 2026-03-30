package com.tplinkra.iot.devices.common;

/* JADX INFO: loaded from: classes7.dex */
public class UpnpCommStatus {
    private UpnpDesc desc;
    private UpnpStatus status;
    private long timestamp;

    public UpnpDesc getDesc() {
        return this.desc;
    }

    public UpnpStatus getStatus() {
        return this.status;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setDesc(UpnpDesc upnpDesc) {
        this.desc = upnpDesc;
    }

    public void setStatus(UpnpStatus upnpStatus) {
        this.status = upnpStatus;
    }

    public void setTimestamp(long j11) {
        this.timestamp = j11;
    }
}
