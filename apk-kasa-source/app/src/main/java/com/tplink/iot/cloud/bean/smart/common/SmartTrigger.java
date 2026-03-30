package com.tplink.iot.cloud.bean.smart.common;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SmartTrigger {
    private Byte condition;
    private boolean isManual;
    private List<SmartScheduleSetting> schedules;
    private List<SmartTerminalTrigger> terminals;
    private List<SmartThingTrigger> things;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartTrigger smartTrigger = (SmartTrigger) obj;
        return this.isManual == smartTrigger.isManual && Objects.equals(this.condition, smartTrigger.condition) && Objects.equals(this.schedules, smartTrigger.schedules) && Objects.equals(this.things, smartTrigger.things) && Objects.equals(this.terminals, smartTrigger.terminals);
    }

    public Byte getCondition() {
        return this.condition;
    }

    public List<SmartScheduleSetting> getSchedules() {
        return this.schedules;
    }

    public List<SmartTerminalTrigger> getTerminals() {
        return this.terminals;
    }

    public List<SmartThingTrigger> getThings() {
        return this.things;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.isManual), this.condition, this.schedules, this.things, this.terminals);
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

    public void setSchedules(List<SmartScheduleSetting> list) {
        this.schedules = list;
    }

    public void setTerminals(List<SmartTerminalTrigger> list) {
        this.terminals = list;
    }

    public void setThings(List<SmartThingTrigger> list) {
        this.things = list;
    }
}
