package com.tplink.iot.cloud.bean.cloudvideo.common;

/* JADX INFO: loaded from: classes4.dex */
public class DowngradeToHandle {
    private long downgradeTimestamp;
    private int newDeviceNum;
    private String subscriptionId;

    public long getDowngradeTimestamp() {
        return this.downgradeTimestamp;
    }

    public int getNewDeviceNum() {
        return this.newDeviceNum;
    }

    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public void setDowngradeTimestamp(long j11) {
        this.downgradeTimestamp = j11;
    }

    public void setNewDeviceNum(int i11) {
        this.newDeviceNum = i11;
    }

    public void setSubscriptionId(String str) {
        this.subscriptionId = str;
    }
}
