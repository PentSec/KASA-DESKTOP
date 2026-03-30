package com.tplink.iot.cloud.bean.thing.result;

import com.tplink.iot.cloud.bean.thing.common.SubThingSetupInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class SubThingScanListResult {

    @c("child_device_list")
    private List<SubThingSetupInfo> childDeviceList;

    @c("scan_status")
    private String scanStatus;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ScanStatus {
        public static final String STATUS_IDLE = "idle";
        public static final String STATUS_SCANNING = "scanning";
    }

    public List<SubThingSetupInfo> getChildDeviceList() {
        return this.childDeviceList;
    }

    public String getScanStatus() {
        return this.scanStatus;
    }

    public void setChildDeviceList(List<SubThingSetupInfo> list) {
        this.childDeviceList = list;
    }

    public void setScanStatus(String str) {
        this.scanStatus = str;
    }
}
