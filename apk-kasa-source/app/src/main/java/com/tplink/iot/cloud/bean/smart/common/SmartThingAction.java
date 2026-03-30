package com.tplink.iot.cloud.bean.smart.common;

import com.tplink.iot.cloud.bean.common.Base64TypeAdapter;
import com.tplink.iot.cloud.bean.common.MapJsonAdapter;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import java.util.Map;
import java.util.Objects;
import z3.b;

/* JADX INFO: loaded from: classes4.dex */
public class SmartThingAction {
    private String avatarUrl;
    private String category;
    private SmartCloudAction cloudAction;
    private int delaySeconds;
    private String deviceType;
    private SmartThingFutureAction futureAction;
    private String hwVer;
    private boolean isSubThing;
    private String model;

    @b(Base64TypeAdapter.class)
    private String nickname;
    private ThingServiceParams service;

    @b(MapJsonAdapter.class)
    private Map<String, Object> stateDesired;
    private String thingName;

    public SmartThingAction() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartThingAction smartThingAction = (SmartThingAction) obj;
        return this.isSubThing == smartThingAction.isSubThing && this.delaySeconds == smartThingAction.delaySeconds && Objects.equals(this.thingName, smartThingAction.thingName) && Objects.equals(this.nickname, smartThingAction.nickname) && Objects.equals(this.avatarUrl, smartThingAction.avatarUrl) && Objects.equals(this.deviceType, smartThingAction.deviceType) && Objects.equals(this.hwVer, smartThingAction.hwVer) && Objects.equals(this.model, smartThingAction.model) && cq.b.a(this.stateDesired, smartThingAction.stateDesired) && Objects.equals(this.service, smartThingAction.service) && Objects.equals(this.cloudAction, smartThingAction.cloudAction) && Objects.equals(this.futureAction, smartThingAction.futureAction);
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getCategory() {
        return this.category;
    }

    public SmartCloudAction getCloudAction() {
        return this.cloudAction;
    }

    public int getDelaySeconds() {
        return this.delaySeconds;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public SmartThingFutureAction getFutureAction() {
        return this.futureAction;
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

    public ThingServiceParams getService() {
        return this.service;
    }

    public Map<String, Object> getStateDesired() {
        return this.stateDesired;
    }

    public String getThingName() {
        return this.thingName;
    }

    public int hashCode() {
        return Objects.hash(this.thingName, this.nickname, this.avatarUrl, Boolean.valueOf(this.isSubThing), this.deviceType, this.hwVer, this.model, this.stateDesired, this.service, this.cloudAction, Integer.valueOf(this.delaySeconds), this.futureAction);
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

    public void setCloudAction(SmartCloudAction smartCloudAction) {
        this.cloudAction = smartCloudAction;
    }

    public void setDelaySeconds(int i11) {
        this.delaySeconds = i11;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setFutureAction(SmartThingFutureAction smartThingFutureAction) {
        this.futureAction = smartThingFutureAction;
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

    public void setService(ThingServiceParams thingServiceParams) {
        this.service = thingServiceParams;
    }

    public void setStateDesired(Map<String, Object> map) {
        this.stateDesired = map;
    }

    public void setSubThing(boolean z11) {
        this.isSubThing = z11;
    }

    public void setThingName(String str) {
        this.thingName = str;
    }

    public SmartThingAction(String str, Map<String, Object> map, int i11) {
        this.thingName = str;
        this.stateDesired = map;
        this.delaySeconds = i11;
    }

    public SmartThingAction(String str, ThingServiceParams thingServiceParams, int i11) {
        this.thingName = str;
        this.service = thingServiceParams;
        this.delaySeconds = i11;
    }

    public SmartThingAction(String str, SmartThingFutureAction smartThingFutureAction, int i11) {
        this.thingName = str;
        this.futureAction = smartThingFutureAction;
        this.delaySeconds = i11;
    }
}
