package com.tplink.libiotcloud.bean.cloudvideo;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceIdListResultV2 {
    private List<DeviceParams> supportedDeviceList;

    public static class DeviceParams {
        private String deviceId;
        private String deviceType;

        public String getDeviceId() {
            return this.deviceId;
        }

        public String getDeviceType() {
            return this.deviceType;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setDeviceType(String str) {
            this.deviceType = str;
        }
    }

    public List<DeviceParams> getSupportedDeviceIdList() {
        return this.supportedDeviceList;
    }

    public void setSupportedDeviceIdList(List<DeviceParams> list) {
        this.supportedDeviceList = list;
    }
}
