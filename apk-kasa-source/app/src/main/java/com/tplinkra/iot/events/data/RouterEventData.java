package com.tplinkra.iot.events.data;

import com.tplinkra.iot.context.DeviceContextImpl;

/* JADX INFO: loaded from: classes7.dex */
public class RouterEventData extends EventData {
    private DeviceContextImpl clientInfo;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72898id;
    private String name;
    private String reason;

    public DeviceContextImpl getClientInfo() {
        return this.clientInfo;
    }

    public Long getId() {
        return this.f72898id;
    }

    public String getName() {
        return this.name;
    }

    public String getReason() {
        return this.reason;
    }

    public void setClientInfo(DeviceContextImpl deviceContextImpl) {
        this.clientInfo = deviceContextImpl;
    }

    public void setId(Long l11) {
        this.f72898id = l11;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setReason(String str) {
        this.reason = str;
    }
}
