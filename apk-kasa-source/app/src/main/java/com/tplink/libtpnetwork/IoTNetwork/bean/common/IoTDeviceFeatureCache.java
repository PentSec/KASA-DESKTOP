package com.tplink.libtpnetwork.IoTNetwork.bean.common;

import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class IoTDeviceFeatureCache {

    @c("component_list")
    private List<ComponentBean> componentList;

    @c("firmware_version")
    private String firmwareVersion;

    public IoTDeviceFeatureCache() {
    }

    public List<ComponentBean> getComponentList() {
        return this.componentList;
    }

    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public void setComponentList(List<ComponentBean> list) {
        this.componentList = list;
    }

    public void setFirmwareVersion(String str) {
        this.firmwareVersion = str;
    }

    public IoTDeviceFeatureCache(String str, List<ComponentBean> list) {
        this.firmwareVersion = str;
        this.componentList = list;
    }
}
