package com.tplink.iot.cloud.bean.cloudvideo.result;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CloudVideoPageListResult<T> {
    private String deviceId;
    private List<T> index = new ArrayList();
    private int page;
    private int pageSize;
    private long total;

    public String getDeviceId() {
        return this.deviceId;
    }

    public List<T> getIndex() {
        return this.index;
    }

    public int getPage() {
        return this.page;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public long getTotal() {
        return this.total;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setIndex(List<T> list) {
        this.index = list;
    }

    public void setPage(int i11) {
        this.page = i11;
    }

    public void setPageSize(int i11) {
        this.pageSize = i11;
    }

    public void setTotal(long j11) {
        this.total = j11;
    }
}
