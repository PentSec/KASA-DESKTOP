package com.tplink.iot.model.notification;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceNotificationBean {
    boolean isSubscribe;
    BaseALIoTDevice mAlIoTDevice;

    public DeviceNotificationBean(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        this.mAlIoTDevice = baseALIoTDevice;
        this.isSubscribe = z11;
    }

    public BaseALIoTDevice getAlIoTDevice() {
        return this.mAlIoTDevice;
    }

    public boolean isSubscribe() {
        return this.isSubscribe;
    }

    public void setAlIoTDevice(BaseALIoTDevice baseALIoTDevice) {
        this.mAlIoTDevice = baseALIoTDevice;
    }

    public void setSubscribe(boolean z11) {
        this.isSubscribe = z11;
    }
}
