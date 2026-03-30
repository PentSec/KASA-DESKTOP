package com.tplink.iot.cloud.bean.smart.common;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SmartTerminalTrigger {
    private String alias;
    private PlaceCondition placeCondition;
    private String terminalId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartTerminalTrigger smartTerminalTrigger = (SmartTerminalTrigger) obj;
        return Objects.equals(this.alias, smartTerminalTrigger.alias) && Objects.equals(this.terminalId, smartTerminalTrigger.terminalId) && Objects.equals(this.placeCondition, smartTerminalTrigger.placeCondition);
    }

    public String getAlias() {
        return this.alias;
    }

    public PlaceCondition getPlaceCondition() {
        return this.placeCondition;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public int hashCode() {
        return Objects.hash(this.alias, this.terminalId, this.placeCondition);
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setPlaceCondition(PlaceCondition placeCondition) {
        this.placeCondition = placeCondition;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }
}
