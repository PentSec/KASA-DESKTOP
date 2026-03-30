package com.tplink.iot.cloud.bean.thing.params;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThingCommonDeviceParams {
    private boolean isCommon;
    private List<String> thingNames;

    public ThingCommonDeviceParams() {
    }

    public List<String> getThingNames() {
        return this.thingNames;
    }

    public boolean isCommon() {
        return this.isCommon;
    }

    public void setCommon(boolean z11) {
        this.isCommon = z11;
    }

    public void setThingNames(List<String> list) {
        this.thingNames = list;
    }

    public ThingCommonDeviceParams(boolean z11, List<String> list) {
        this.isCommon = z11;
        this.thingNames = list;
    }
}
