package com.tplink.iot.cloud.bean.thing.params;

import com.tplink.iot.cloud.bean.smart.common.SmartPendingConfig;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class ThingEventParams {
    private String name;
    private List<SmartThingTriggerState> paramList;
    private SmartPendingConfig pending;

    public ThingEventParams() {
    }

    public boolean equals(Object obj) {
        List<SmartThingTriggerState> list;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ThingEventParams thingEventParams = (ThingEventParams) obj;
        if (!Objects.equals(this.name, thingEventParams.name)) {
            return false;
        }
        List<SmartThingTriggerState> list2 = this.paramList;
        return !((list2 == null || list2.isEmpty()) && ((list = thingEventParams.paramList) == null || list.isEmpty())) ? Objects.equals(this.paramList, thingEventParams.paramList) : Objects.equals(this.pending, thingEventParams.pending);
    }

    public String getName() {
        return this.name;
    }

    public List<SmartThingTriggerState> getParamList() {
        return this.paramList;
    }

    public SmartPendingConfig getPending() {
        return this.pending;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.paramList, this.pending);
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParamList(List<SmartThingTriggerState> list) {
        this.paramList = list;
    }

    public void setPending(SmartPendingConfig smartPendingConfig) {
        this.pending = smartPendingConfig;
    }

    public ThingEventParams(String str) {
        this.name = str;
    }

    public ThingEventParams(String str, List<SmartThingTriggerState> list) {
        this.name = str;
        this.paramList = list;
    }
}
