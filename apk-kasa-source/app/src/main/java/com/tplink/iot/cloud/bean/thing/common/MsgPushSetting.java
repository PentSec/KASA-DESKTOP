package com.tplink.iot.cloud.bean.thing.common;

import com.tplink.iot.cloud.bean.smart.common.SmartPeriodSetting;

/* JADX INFO: loaded from: classes4.dex */
public class MsgPushSetting {
    private SmartPeriodSetting effectivePeriod;
    private boolean enabled;
    private String eventId;

    public MsgPushSetting() {
    }

    public SmartPeriodSetting getEffectivePeriod() {
        return this.effectivePeriod;
    }

    public String getEventId() {
        return this.eventId;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEffectivePeriod(SmartPeriodSetting smartPeriodSetting) {
        this.effectivePeriod = smartPeriodSetting;
    }

    public void setEnabled(boolean z11) {
        this.enabled = z11;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public MsgPushSetting(String str, boolean z11) {
        this.eventId = str;
        this.enabled = z11;
    }

    public MsgPushSetting(String str, boolean z11, SmartPeriodSetting smartPeriodSetting) {
        this.eventId = str;
        this.enabled = z11;
        this.effectivePeriod = smartPeriodSetting;
    }
}
