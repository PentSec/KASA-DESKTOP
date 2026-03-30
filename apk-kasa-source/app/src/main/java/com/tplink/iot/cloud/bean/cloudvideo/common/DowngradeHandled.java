package com.tplink.iot.cloud.bean.cloudvideo.common;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DowngradeHandled {
    private long deviceRemovalTime;
    private int newDeviceNum;
    private List<RemovedDevice> removedDeviceList;
    private String subscriptionId;

    public long getDeviceRemovalTime() {
        return this.deviceRemovalTime;
    }

    public int getNewDeviceNum() {
        return this.newDeviceNum;
    }

    public List<RemovedDevice> getRemovedDeviceList() {
        return this.removedDeviceList;
    }

    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public void setDeviceRemovalTime(long j11) {
        this.deviceRemovalTime = j11;
    }

    public void setNewDeviceNum(int i11) {
        this.newDeviceNum = i11;
    }

    public void setRemovedDeviceList(List<RemovedDevice> list) {
        this.removedDeviceList = list;
    }

    public void setSubscriptionId(String str) {
        this.subscriptionId = str;
    }
}
