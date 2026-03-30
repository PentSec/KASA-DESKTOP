package com.tplink.cloud.bean.device.result;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceListPageResult extends DeviceListResult {
    private int currentIndex;
    private int totalNum;

    public int getCurrentIndex() {
        return this.currentIndex;
    }

    public int getTotalNum() {
        return this.totalNum;
    }

    public void setCurrentIndex(int i11) {
        this.currentIndex = i11;
    }

    public void setTotalNum(int i11) {
        this.totalNum = i11;
    }
}
