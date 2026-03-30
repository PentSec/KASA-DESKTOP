package com.tplink.libiotcloud.bean;

/* JADX INFO: loaded from: classes6.dex */
public class ThingListPageParams {
    private int page;
    private int pageSize;

    public ThingListPageParams(int i11, int i12) {
        this.page = i11;
        this.pageSize = i12;
    }

    public int getPage() {
        return this.page;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPage(int i11) {
        this.page = i11;
    }

    public void setPageSize(int i11) {
        this.pageSize = i11;
    }
}
