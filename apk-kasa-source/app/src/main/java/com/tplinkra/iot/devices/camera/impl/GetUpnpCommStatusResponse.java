package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.common.UpnpCommStatus;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GetUpnpCommStatusResponse extends Response {
    private List<UpnpCommStatus> commStatusList;

    public List<UpnpCommStatus> getCommStatusList() {
        return this.commStatusList;
    }

    public void setCommStatusList(List<UpnpCommStatus> list) {
        this.commStatusList = list;
    }
}
