package com.tplink.libbasenetwork.base;

import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplinkra.tpcommon.model.smartlife.iot.Module;
import z3.c;

/* JADX INFO: compiled from: BaseDeviceCache.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    @c(Module.CLOUD)
    protected DeviceInfoResult cloudIoTDevice;
    protected EnumIoTDeviceState deviceState = EnumIoTDeviceState.OFFLINE;
    protected ThingDevice thingDevice;

    public DeviceInfoResult getCloudIoTDevice() {
        return this.cloudIoTDevice;
    }

    public EnumIoTDeviceState getDeviceState() {
        return this.deviceState;
    }

    public ThingDevice getThingDevice() {
        return this.thingDevice;
    }

    protected boolean isLocalOnly() {
        return this.cloudIoTDevice == null && this.thingDevice == null;
    }

    protected void saveDeviceState(EnumIoTDeviceState enumIoTDeviceState) {
        if (isLocalOnly()) {
            this.deviceState = EnumIoTDeviceState.OFFLINE;
        } else {
            this.deviceState = enumIoTDeviceState;
        }
    }

    public void setCloudIoTDevice(DeviceInfoResult deviceInfoResult) {
        this.cloudIoTDevice = deviceInfoResult;
    }

    public void setDeviceState(EnumIoTDeviceState enumIoTDeviceState) {
        this.deviceState = enumIoTDeviceState;
    }

    public void setThingDevice(ThingDevice thingDevice) {
        this.thingDevice = thingDevice;
    }
}
