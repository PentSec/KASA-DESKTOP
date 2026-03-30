package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.device.AbstractDevice;

/* JADX INFO: loaded from: classes7.dex */
public class CollectDeviceLogsRequest extends Request {
    private String deviceId;

    /* JADX INFO: renamed from: pa, reason: collision with root package name */
    private Integer f72834pa;

    public enum PA {
        DEVICE_HEALTH_INFO(10000),
        ASYNC_DEVICE_SYSLOG(20000),
        ASYNC_DEVICE_HEALTH_INFO(30000);


        /* JADX INFO: renamed from: pa, reason: collision with root package name */
        private Integer f72835pa;

        PA(Integer num) {
            this.f72835pa = num;
        }

        public Integer getPa() {
            return this.f72835pa;
        }
    }

    public static boolean containsPA(Integer num) {
        for (PA pa2 : PA.values()) {
            if (pa2.f72835pa.equals(num)) {
                return true;
            }
        }
        return false;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.collectDeviceLogs;
    }

    public Integer getPa() {
        return this.f72834pa;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setPa(Integer num) {
        this.f72834pa = num;
    }
}
