package com.tplink.iot.cloud.bean.family.result;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FamilyCategoryOrderResult {
    private List<String> categories;
    private Long recordTimestamp;

    public List<String> getCategories() {
        return this.categories;
    }

    public Long getRecordTimestamp() {
        return this.recordTimestamp;
    }

    public void setCategories(List<String> list) {
        this.categories = list;
    }

    public void setRecordTimestamp(Long l11) {
        this.recordTimestamp = l11;
    }
}
