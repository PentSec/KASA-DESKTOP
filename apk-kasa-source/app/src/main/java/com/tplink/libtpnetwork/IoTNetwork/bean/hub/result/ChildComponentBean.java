package com.tplink.libtpnetwork.IoTNetwork.bean.hub.result;

import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ChildComponentBean {

    @c("component_list")
    private List<ComponentBean> componentList;

    @c("device_id")
    private String deviceId;

    public List<ComponentBean> getComponentList() {
        return this.componentList;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setComponentList(List<ComponentBean> list) {
        this.componentList = list;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
