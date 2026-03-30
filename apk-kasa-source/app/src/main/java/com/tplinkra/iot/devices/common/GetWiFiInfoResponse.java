package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GetWiFiInfoResponse extends Response {
    private List<AccessPoint> wifiInfoList;

    public List<AccessPoint> getWifiInfoList() {
        return this.wifiInfoList;
    }

    public void setWifiInfoList(List<AccessPoint> list) {
        this.wifiInfoList = list;
    }
}
