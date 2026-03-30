package com.tplink.libtpnetwork.IoTNetwork.bean.group;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class GroupSyncResult {
    private List<String> failedDeviceList;
    private int requestReq;

    public GroupSyncResult() {
    }

    public List<String> getFailedDeviceList() {
        return this.failedDeviceList;
    }

    public int getRequestReq() {
        return this.requestReq;
    }

    public void setFailedDeviceList(List<String> list) {
        this.failedDeviceList = list;
    }

    public void setRequestReq(int i11) {
        this.requestReq = i11;
    }

    public GroupSyncResult(List<String> list, int i11) {
        this.failedDeviceList = list;
        this.requestReq = i11;
    }
}
