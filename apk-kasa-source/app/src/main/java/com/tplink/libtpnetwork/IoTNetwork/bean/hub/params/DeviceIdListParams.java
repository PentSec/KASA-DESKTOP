package com.tplink.libtpnetwork.IoTNetwork.bean.hub.params;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceIdListParams {

    @c("child_device_list")
    private List<DeviceIdBean> childDeviceList;

    public DeviceIdListParams() {
    }

    public List<DeviceIdBean> getChildDeviceList() {
        return this.childDeviceList;
    }

    public void setChildDeviceList(List<DeviceIdBean> list) {
        this.childDeviceList = list;
    }

    public DeviceIdListParams(List<DeviceIdBean> list) {
        this.childDeviceList = list;
    }
}
