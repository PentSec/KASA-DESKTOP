package com.tplink.iot.cloud.bean.group.params;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GroupThingListParams {
    private List<String> thingNames;

    public GroupThingListParams() {
    }

    public List<String> getThingNames() {
        return this.thingNames;
    }

    public void setThingNames(List<String> list) {
        this.thingNames = list;
    }

    public GroupThingListParams(List<String> list) {
        this.thingNames = list;
    }
}
