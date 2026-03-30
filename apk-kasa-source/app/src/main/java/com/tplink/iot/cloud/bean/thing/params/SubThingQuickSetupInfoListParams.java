package com.tplink.iot.cloud.bean.thing.params;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SubThingQuickSetupInfoListParams {
    private List<SubThingQuickSetupInfoParams> dataList;

    public SubThingQuickSetupInfoListParams() {
    }

    public List<SubThingQuickSetupInfoParams> getDataList() {
        return this.dataList;
    }

    public void setDataList(List<SubThingQuickSetupInfoParams> list) {
        this.dataList = list;
    }

    public SubThingQuickSetupInfoListParams(List<SubThingQuickSetupInfoParams> list) {
        this.dataList = list;
    }
}
