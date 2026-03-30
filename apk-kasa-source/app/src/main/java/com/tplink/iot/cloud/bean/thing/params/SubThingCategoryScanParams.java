package com.tplink.iot.cloud.bean.thing.params;

import com.tplink.iot.cloud.bean.thing.common.SubThingCategoryBean;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class SubThingCategoryScanParams {

    @c("scan_list")
    private List<SubThingCategoryBean> scanList;

    public List<SubThingCategoryBean> getScanList() {
        return this.scanList;
    }

    public void setScanList(List<SubThingCategoryBean> list) {
        this.scanList = list;
    }
}
