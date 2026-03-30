package com.tplink.iot.cloud.bean.family.params;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FamilyCategoryOrderParams {
    private List<String> categories;

    public FamilyCategoryOrderParams(List<String> list) {
        this.categories = list;
    }

    public List<String> getCategories() {
        return this.categories;
    }

    public void setCategories(List<String> list) {
        this.categories = list;
    }
}
