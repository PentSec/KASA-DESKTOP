package com.tplink.iot.cloud.bean.smart.common;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SmartLogTrigger {
    private Byte condition;
    private boolean isManual;
    private SmartScheduleSetting schedule;
    private List<SmartThingTrigger> things;

    public Byte getCondition() {
        return this.condition;
    }

    public SmartScheduleSetting getSchedule() {
        return this.schedule;
    }

    public List<SmartThingTrigger> getThings() {
        return this.things;
    }

    public boolean isManual() {
        return this.isManual;
    }

    public void setCondition(Byte b11) {
        this.condition = b11;
    }

    public void setManual(boolean z11) {
        this.isManual = z11;
    }

    public void setSchedule(SmartScheduleSetting smartScheduleSetting) {
        this.schedule = smartScheduleSetting;
    }

    public void setThings(List<SmartThingTrigger> list) {
        this.things = list;
    }
}
