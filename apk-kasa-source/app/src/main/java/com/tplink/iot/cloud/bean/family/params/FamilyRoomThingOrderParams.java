package com.tplink.iot.cloud.bean.family.params;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FamilyRoomThingOrderParams {
    private List<String> thingOrders;

    public FamilyRoomThingOrderParams(List<String> list) {
        this.thingOrders = list;
    }

    public List<String> getThingOrders() {
        return this.thingOrders;
    }

    public void setThingOrders(List<String> list) {
        this.thingOrders = list;
    }
}
