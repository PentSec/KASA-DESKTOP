package com.tplink.libiotcloud.bean.cloudvideo;

import com.tplink.iot.cloud.bean.cloudvideo.common.CloudVideoDevice;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class CloudVideoDevicesResultV2 {
    private List<CloudVideoDevice> deviceList;

    public List<CloudVideoDevice> getDeviceList() {
        return this.deviceList;
    }

    public void setDeviceList(List<CloudVideoDevice> list) {
        this.deviceList = list;
    }
}
