package com.tplink.cloud.bean.device.params;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceConfigInfoParams {
    private boolean avatarNeeded;
    private List<String> deviceIdList;

    public DeviceConfigInfoParams() {
    }

    public List<String> getDeviceIdList() {
        return this.deviceIdList;
    }

    public boolean isAvatarNeeded() {
        return this.avatarNeeded;
    }

    public void setAvatarNeeded(boolean z11) {
        this.avatarNeeded = z11;
    }

    public void setDeviceIdList(List<String> list) {
        this.deviceIdList = list;
    }

    public DeviceConfigInfoParams(List<String> list, boolean z11) {
        this.deviceIdList = list;
        this.avatarNeeded = z11;
    }
}
