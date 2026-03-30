package com.tplink.libtapocameranetwork.bean;

import com.tplink.libtapocameranetwork.model.ComponentBean;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CameraDeviceFeatureCache {

    @c("component_list")
    private List<ComponentBean> componentList;

    @c("firmware_version")
    private String firmwareVersion;

    public CameraDeviceFeatureCache() {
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

    public CameraDeviceFeatureCache(String str, List<ComponentBean> list) {
        this.firmwareVersion = str;
        this.componentList = list;
    }
}
