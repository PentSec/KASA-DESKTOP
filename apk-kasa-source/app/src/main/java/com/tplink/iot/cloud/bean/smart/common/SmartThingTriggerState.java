package com.tplink.iot.cloud.bean.smart.common;

import com.tplink.iot.cloud.enumerate.StateOperator;
import com.tplink.iot.cloud.enumerate.StateValueDataType;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SmartThingTriggerState {
    private StateValueDataType dataType;
    private String key;

    /* JADX INFO: renamed from: op, reason: collision with root package name */
    private StateOperator f24857op;
    private SmartThingTriggerStateValue value;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartThingTriggerState smartThingTriggerState = (SmartThingTriggerState) obj;
        return Objects.equals(this.key, smartThingTriggerState.key) && Objects.equals(this.value, smartThingTriggerState.value) && this.dataType == smartThingTriggerState.dataType && this.f24857op == smartThingTriggerState.f24857op;
    }

    public StateValueDataType getDataType() {
        return this.dataType;
    }

    public String getKey() {
        return this.key;
    }

    public StateOperator getOp() {
        return this.f24857op;
    }

    public SmartThingTriggerStateValue getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(this.key, this.value, this.dataType, this.f24857op);
    }

    public void setDataType(StateValueDataType stateValueDataType) {
        this.dataType = stateValueDataType;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setOp(StateOperator stateOperator) {
        this.f24857op = stateOperator;
    }

    public void setValue(SmartThingTriggerStateValue smartThingTriggerStateValue) {
        this.value = smartThingTriggerStateValue;
    }
}
