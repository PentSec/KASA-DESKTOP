package com.tplink.iot.cloud.bean.thing.result;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThingCommonDeviceResult {
    private List<ThingFailResult> failThingList;

    public List<ThingFailResult> getFailThingList() {
        return this.failThingList;
    }

    public void setFailThingList(List<ThingFailResult> list) {
        this.failThingList = list;
    }
}
