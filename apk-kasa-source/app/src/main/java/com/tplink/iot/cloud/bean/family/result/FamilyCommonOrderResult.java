package com.tplink.iot.cloud.bean.family.result;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FamilyCommonOrderResult {
    private List<String> commonOrders;
    private Long recordTimestamp;

    public List<String> getCommonOrders() {
        return this.commonOrders;
    }

    public Long getRecordTimestamp() {
        return this.recordTimestamp;
    }

    public void setCommonOrders(List<String> list) {
        this.commonOrders = list;
    }

    public void setRecordTimestamp(Long l11) {
        this.recordTimestamp = l11;
    }
}
