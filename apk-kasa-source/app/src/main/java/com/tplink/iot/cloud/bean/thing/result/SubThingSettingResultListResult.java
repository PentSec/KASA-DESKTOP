package com.tplink.iot.cloud.bean.thing.result;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SubThingSettingResultListResult {
    private List<SubThingSettingResult> resultList;

    public SubThingSettingResultListResult() {
    }

    public List<SubThingSettingResult> getResultList() {
        return this.resultList;
    }

    public void setResultList(List<SubThingSettingResult> list) {
        this.resultList = list;
    }

    public SubThingSettingResultListResult(List<SubThingSettingResult> list) {
        this.resultList = list;
    }
}
