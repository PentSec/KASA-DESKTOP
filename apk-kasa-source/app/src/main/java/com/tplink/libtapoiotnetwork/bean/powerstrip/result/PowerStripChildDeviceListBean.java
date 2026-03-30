package com.tplink.libtapoiotnetwork.bean.powerstrip.result;

import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class PowerStripChildDeviceListBean {

    @c("child_device_list")
    private List<IoTPowerStripDevice> childDeviceList;

    @c("start_index")
    private int startIndex;
    private int sum;

    public List<IoTPowerStripDevice> getChildDeviceList() {
        return this.childDeviceList;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public int getSum() {
        return this.sum;
    }

    public void setChildDeviceList(List<IoTPowerStripDevice> list) {
        this.childDeviceList = list;
    }

    public void setStartIndex(int i11) {
        this.startIndex = i11;
    }

    public void setSum(int i11) {
        this.sum = i11;
    }
}
