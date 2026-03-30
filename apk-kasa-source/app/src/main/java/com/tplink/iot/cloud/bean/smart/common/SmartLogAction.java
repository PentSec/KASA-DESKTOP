package com.tplink.iot.cloud.bean.smart.common;

/* JADX INFO: loaded from: classes4.dex */
public class SmartLogAction {
    private SmartReferAction smart;
    private SmartThingAction thing;

    public SmartReferAction getSmart() {
        return this.smart;
    }

    public SmartThingAction getThing() {
        return this.thing;
    }

    public void setSmart(SmartReferAction smartReferAction) {
        this.smart = smartReferAction;
    }

    public void setThing(SmartThingAction smartThingAction) {
        this.thing = smartThingAction;
    }
}
