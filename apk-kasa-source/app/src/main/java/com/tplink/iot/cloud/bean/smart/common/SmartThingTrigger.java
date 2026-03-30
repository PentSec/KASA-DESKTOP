package com.tplink.iot.cloud.bean.smart.common;

import com.tplink.iot.cloud.bean.common.Base64TypeAdapter;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import java.util.Objects;
import z3.b;

/* JADX INFO: loaded from: classes4.dex */
public class SmartThingTrigger {
    private String avatarUrl;
    private String category;
    private String deviceType;
    private ThingEventParams event;
    private String hwVer;
    private boolean isSubThing;
    private String model;

    @b(Base64TypeAdapter.class)
    private String nickname;
    private SmartThingStateReported stateReported;
    private String thingName;
    private String thingTriggerId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartThingTrigger smartThingTrigger = (SmartThingTrigger) obj;
        return this.isSubThing == smartThingTrigger.isSubThing && Objects.equals(this.thingName, smartThingTrigger.thingName) && Objects.equals(this.nickname, smartThingTrigger.nickname) && Objects.equals(this.avatarUrl, smartThingTrigger.avatarUrl) && Objects.equals(this.deviceType, smartThingTrigger.deviceType) && Objects.equals(this.hwVer, smartThingTrigger.hwVer) && Objects.equals(this.model, smartThingTrigger.model) && Objects.equals(this.stateReported, smartThingTrigger.stateReported) && Objects.equals(this.event, smartThingTrigger.event) && Objects.equals(this.thingTriggerId, smartThingTrigger.thingTriggerId);
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getCategory() {
        return this.category;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public ThingEventParams getEvent() {
        return this.event;
    }

    public String getHwVer() {
        return this.hwVer;
    }

    public String getModel() {
        return this.model;
    }

    public String getNickname() {
        return this.nickname;
    }

    public SmartThingStateReported getStateReported() {
        return this.stateReported;
    }

    public String getThingName() {
        return this.thingName;
    }

    public String getThingTriggerId() {
        return this.thingTriggerId;
    }

    public int hashCode() {
        return Objects.hash(this.thingName, this.nickname, this.avatarUrl, Boolean.valueOf(this.isSubThing), this.deviceType, this.hwVer, this.model, this.stateReported, this.event, this.category, this.thingTriggerId);
    }

    public boolean isSubThing() {
        return this.isSubThing;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setEvent(ThingEventParams thingEventParams) {
        this.event = thingEventParams;
    }

    public void setHwVer(String str) {
        this.hwVer = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setStateReported(SmartThingStateReported smartThingStateReported) {
        this.stateReported = smartThingStateReported;
    }

    public void setSubThing(boolean z11) {
        this.isSubThing = z11;
    }

    public void setThingName(String str) {
        this.thingName = str;
    }

    public void setThingTriggerId(String str) {
        this.thingTriggerId = str;
    }
}
