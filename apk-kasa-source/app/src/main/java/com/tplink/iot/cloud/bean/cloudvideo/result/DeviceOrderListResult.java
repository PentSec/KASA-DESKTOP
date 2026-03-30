package com.tplink.iot.cloud.bean.cloudvideo.result;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceOrderListResult<T> {
    private List<T> deviceList = new ArrayList();
    private int page;
    private int pageSize;
    private long total;

    public List<T> getDeviceList() {
        return this.deviceList;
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

    public void setDeviceList(List<T> list) {
        this.deviceList = list;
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
