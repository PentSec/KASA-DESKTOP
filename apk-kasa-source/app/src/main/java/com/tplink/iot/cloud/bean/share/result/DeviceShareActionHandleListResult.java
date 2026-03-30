package com.tplink.iot.cloud.bean.share.result;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareActionHandleListResult {
    private List<DeviceShareActionHandleResult> failList;
    private List<DeviceShareActionHandleResult> handleList;

    public List<DeviceShareActionHandleResult> getFailList() {
        return this.failList;
    }

    public List<DeviceShareActionHandleResult> getHandleList() {
        return this.handleList;
    }

    public void setFailList(List<DeviceShareActionHandleResult> list) {
        this.failList = list;
    }

    public void setHandleList(List<DeviceShareActionHandleResult> list) {
        this.handleList = list;
    }
}
