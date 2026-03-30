package com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class WirelessScanInfoResult {

    @c("ap_list")
    private List<WirelessScanInfoBean> apList;

    @c("start_index")
    private int startIndex;
    private int sum;

    @c("wep_supported")
    private boolean wepSupported;

    public List<WirelessScanInfoBean> getApList() {
        return this.apList;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public int getSum() {
        return this.sum;
    }

    public boolean isWepSupported() {
        return this.wepSupported;
    }

    public void setApList(List<WirelessScanInfoBean> list) {
        this.apList = list;
    }

    public void setStartIndex(int i11) {
        this.startIndex = i11;
    }

    public void setSum(int i11) {
        this.sum = i11;
    }

    public void setWepSupported(boolean z11) {
        this.wepSupported = z11;
    }
}
