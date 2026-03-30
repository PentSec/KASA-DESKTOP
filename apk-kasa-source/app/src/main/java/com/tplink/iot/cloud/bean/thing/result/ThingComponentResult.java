package com.tplink.iot.cloud.bean.thing.result;

import com.tplink.iot.cloud.bean.thing.common.ThingComponent;
import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingComponentResult {

    @c("component_list")
    private List<ThingComponent> componentList = new ArrayList();

    public List<ThingComponent> getComponentList() {
        return this.componentList;
    }

    public void setComponentList(List<ThingComponent> list) {
        this.componentList = list;
    }
}
