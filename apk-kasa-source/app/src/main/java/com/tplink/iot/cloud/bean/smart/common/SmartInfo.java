package com.tplink.iot.cloud.bean.smart.common;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SmartInfo {
    private SmartAction actionSetting;
    private SmartLocation appLocationInfo;
    private String avatarUrl;
    private SmartPeriodSetting effectivePeriod;
    private boolean enabled;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24854id;
    private String localEdgeThingName;
    private String name;
    private SmartTrigger triggerSetting;

    public SmartInfo() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartInfo smartInfo = (SmartInfo) obj;
        return this.enabled == smartInfo.enabled && Objects.equals(this.f24854id, smartInfo.f24854id) && Objects.equals(this.name, smartInfo.name) && Objects.equals(this.avatarUrl, smartInfo.avatarUrl) && Objects.equals(this.appLocationInfo, smartInfo.appLocationInfo) && Objects.equals(this.triggerSetting, smartInfo.triggerSetting) && Objects.equals(this.actionSetting, smartInfo.actionSetting) && Objects.equals(this.effectivePeriod, smartInfo.effectivePeriod) && Objects.equals(this.localEdgeThingName, smartInfo.localEdgeThingName);
    }

    public SmartAction getActionSetting() {
        return this.actionSetting;
    }

    public SmartLocation getAppLocationInfo() {
        return this.appLocationInfo;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public SmartPeriodSetting getEffectivePeriod() {
        return this.effectivePeriod;
    }

    public String getId() {
        return this.f24854id;
    }

    public String getLocalEdgeThingName() {
        return this.localEdgeThingName;
    }

    public String getName() {
        return this.name;
    }

    public SmartTrigger getTriggerSetting() {
        return this.triggerSetting;
    }

    public int hashCode() {
        return Objects.hash(this.f24854id, this.name, this.avatarUrl, Boolean.valueOf(this.enabled), this.appLocationInfo, this.triggerSetting, this.actionSetting, this.effectivePeriod);
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setActionSetting(SmartAction smartAction) {
        this.actionSetting = smartAction;
    }

    public void setAppLocationInfo(SmartLocation smartLocation) {
        this.appLocationInfo = smartLocation;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setEffectivePeriod(SmartPeriodSetting smartPeriodSetting) {
        this.effectivePeriod = smartPeriodSetting;
    }

    public void setEnabled(boolean z11) {
        this.enabled = z11;
    }

    public void setId(String str) {
        this.f24854id = str;
    }

    public void setLocalEdgeThingName(String str) {
        this.localEdgeThingName = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setTriggerSetting(SmartTrigger smartTrigger) {
        this.triggerSetting = smartTrigger;
    }

    public SmartInfo(String str, String str2, String str3, boolean z11, SmartTrigger smartTrigger, SmartAction smartAction) {
        this(str, str2, str3, z11, null, smartTrigger, smartAction);
    }

    public SmartInfo(String str, String str2, String str3, boolean z11, SmartLocation smartLocation, SmartTrigger smartTrigger, SmartAction smartAction) {
        this.f24854id = str;
        this.name = str2;
        this.avatarUrl = str3;
        this.enabled = z11;
        this.appLocationInfo = smartLocation;
        this.triggerSetting = smartTrigger;
        this.actionSetting = smartAction;
    }
}
