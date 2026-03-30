package com.tplink.iot.cloud.bean.smart.common;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SmartThingStateReported {
    private SmartPendingConfig pending;
    private List<SmartThingTriggerState> stateList;

    public SmartThingStateReported() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartThingStateReported smartThingStateReported = (SmartThingStateReported) obj;
        return Objects.equals(this.stateList, smartThingStateReported.stateList) && Objects.equals(this.pending, smartThingStateReported.pending);
    }

    public SmartPendingConfig getPending() {
        return this.pending;
    }

    public List<SmartThingTriggerState> getStateList() {
        return this.stateList;
    }

    public int hashCode() {
        return Objects.hash(this.stateList, this.pending);
    }

    public void setPending(SmartPendingConfig smartPendingConfig) {
        this.pending = smartPendingConfig;
    }

    public void setStateList(List<SmartThingTriggerState> list) {
        this.stateList = list;
    }

    public SmartThingStateReported(List<SmartThingTriggerState> list) {
        this.stateList = list;
    }
}
