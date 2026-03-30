package com.tplink.iot.cloud.bean.smart.common;

import com.tplink.iot.cloud.bean.common.MapJsonAdapter;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import java.util.Map;
import java.util.Objects;
import z3.b;

/* JADX INFO: loaded from: classes4.dex */
public class SmartGroupAction {
    private String avatarUrl;
    private int delaySeconds;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24853id;
    private String name;
    private ThingServiceParams service;

    @b(MapJsonAdapter.class)
    private Map<String, Object> stateDesired;

    public SmartGroupAction() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartGroupAction smartGroupAction = (SmartGroupAction) obj;
        return this.delaySeconds == smartGroupAction.delaySeconds && Objects.equals(this.f24853id, smartGroupAction.f24853id) && Objects.equals(this.name, smartGroupAction.name) && Objects.equals(this.avatarUrl, smartGroupAction.avatarUrl) && cq.b.a(this.stateDesired, smartGroupAction.stateDesired) && Objects.equals(this.service, smartGroupAction.service);
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public int getDelaySeconds() {
        return this.delaySeconds;
    }

    public String getId() {
        return this.f24853id;
    }

    public String getName() {
        return this.name;
    }

    public ThingServiceParams getService() {
        return this.service;
    }

    public Map<String, Object> getStateDesired() {
        return this.stateDesired;
    }

    public int hashCode() {
        return Objects.hash(this.f24853id, this.name, this.avatarUrl, this.stateDesired, this.service, Integer.valueOf(this.delaySeconds));
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setDelaySeconds(int i11) {
        this.delaySeconds = i11;
    }

    public void setId(String str) {
        this.f24853id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setService(ThingServiceParams thingServiceParams) {
        this.service = thingServiceParams;
    }

    public void setStateDesired(Map<String, Object> map) {
        this.stateDesired = map;
    }

    public SmartGroupAction(String str, String str2, Map<String, Object> map) {
        this.name = str;
        this.avatarUrl = str2;
        this.stateDesired = map;
    }

    public SmartGroupAction(String str, String str2, ThingServiceParams thingServiceParams) {
        this.name = str;
        this.avatarUrl = str2;
        this.service = thingServiceParams;
    }
}
