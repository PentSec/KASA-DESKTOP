package com.tplink.libtapoiotnetwork.bean.wifiswitch.result;

import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class SwitchChildDeviceListBean {

    @c("child_device_list")
    private List<IoTWiFiSwitchDevice> childDeviceList;

    @c("start_index")
    private int startIndex;
    private int sum;

    public List<IoTWiFiSwitchDevice> getChildDeviceList() {
        return this.childDeviceList;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public int getSum() {
        return this.sum;
    }

    public void setChildDeviceList(List<IoTWiFiSwitchDevice> list) {
        this.childDeviceList = list;
    }

    public void setStartIndex(int i11) {
        this.startIndex = i11;
    }

    public void setSum(int i11) {
        this.sum = i11;
    }
}
