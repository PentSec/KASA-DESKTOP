package com.tplink.iot.cloud.bean.cloudvideo.result;

import com.tplink.iot.cloud.bean.cloudvideo.common.CloudVideoDevice;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CloudVideoDevicesResult {
    private List<CloudVideoDevice> deviceList;

    public List<CloudVideoDevice> getDeviceList() {
        return this.deviceList;
    }

    public void setDeviceList(List<CloudVideoDevice> list) {
        this.deviceList = list;
    }
}
