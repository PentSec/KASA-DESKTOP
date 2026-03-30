package com.tplinkra.iot.events.data;

import com.tplinkra.iot.events.Message;

/* JADX INFO: loaded from: classes7.dex */
public class SmartActionEventData extends EventData {
    private String alias;
    private String friendlyDesc;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72900id;
    private Message triggerSrc;

    public String getAlias() {
        return this.alias;
    }

    public String getFriendlyDesc() {
        return this.friendlyDesc;
    }

    public String getId() {
        return this.f72900id;
    }

    public Message getTriggerSrc() {
        return this.triggerSrc;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setFriendlyDesc(String str) {
        this.friendlyDesc = str;
    }

    public void setId(String str) {
        this.f72900id = str;
    }

    public void setTriggerSrc(Message message) {
        this.triggerSrc = message;
    }
}
