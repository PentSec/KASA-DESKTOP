package com.tplink.iot.cloud.bean.thing.common;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingSupportCategory {

    @c("device_category_list")
    private List<SubThingCategoryBean> deviceCategoryList;

    public List<SubThingCategoryBean> getDeviceCategoryList() {
        return this.deviceCategoryList;
    }

    public void setDeviceCategoryList(List<SubThingCategoryBean> list) {
        this.deviceCategoryList = list;
    }
}
