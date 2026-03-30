package com.tplink.libtapoiotnetwork.bean.common;

import android.text.TextUtils;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.h;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.libbasenetwork.base.a;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class IoTDeviceCache extends a {
    private h deviceInfoJson;

    @c(ImagesContract.LOCAL)
    private LocalIoTBaseDevice localIoTDevice;

    public IoTDeviceCache() {
    }

    public h getDeviceInfoJson() {
        return this.deviceInfoJson;
    }

    public String getDeviceModel() {
        DeviceInfoResult deviceInfoResult = this.cloudIoTDevice;
        if (deviceInfoResult != null && !TextUtils.isEmpty(deviceInfoResult.getDeviceModel())) {
            return this.cloudIoTDevice.getDeviceModel();
        }
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null && !TextUtils.isEmpty(thingDevice.getModel())) {
            return this.thingDevice.getModel();
        }
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        return (localIoTBaseDevice == null || TextUtils.isEmpty(localIoTBaseDevice.getModel())) ? "" : this.localIoTDevice.getModel();
    }

    public String getDeviceType() {
        DeviceInfoResult deviceInfoResult = this.cloudIoTDevice;
        if (deviceInfoResult != null && !TextUtils.isEmpty(deviceInfoResult.getDeviceType())) {
            return this.cloudIoTDevice.getDeviceType();
        }
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null && !TextUtils.isEmpty(thingDevice.getDeviceType())) {
            return this.thingDevice.getDeviceType();
        }
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        return (localIoTBaseDevice == null || TextUtils.isEmpty(localIoTBaseDevice.getType())) ? "" : this.localIoTDevice.getType();
    }

    public LocalIoTBaseDevice getLocalIoTDevice() {
        return this.localIoTDevice;
    }

    public boolean isCamera() {
        return EnumDeviceType.TAPO_CAMERA == EnumDeviceType.fromType(getDeviceType()) || EnumDeviceType.TAPO_DOORBELL == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isCameraHub() {
        return yc0.c.g(getDeviceType(), getDeviceModel());
    }

    public boolean isCameraObject() {
        return isCamera() || isCameraHub() || isDoorbell();
    }

    public boolean isDoorbell() {
        return EnumDeviceType.TAPO_DOORBELL == EnumDeviceType.fromType(getDeviceType()) || yc0.c.m(getDeviceType(), getDeviceModel());
    }

    public boolean isRobot() {
        return EnumDeviceType.ROBOVAC == EnumDeviceType.fromType(getDeviceType());
    }

    public void setLocalIoTDevice(LocalIoTBaseDevice localIoTBaseDevice) {
        this.localIoTDevice = localIoTBaseDevice;
    }

    public IoTDeviceCache(ALIoTDevice aLIoTDevice) {
        if (aLIoTDevice.getCloudIoTDevice() != null) {
            this.cloudIoTDevice = aLIoTDevice.getCloudIoTDevice().getDeviceInfo();
        }
        if (aLIoTDevice.getThingDevice() != null) {
            this.thingDevice = aLIoTDevice.getThingDevice();
        }
        this.localIoTDevice = aLIoTDevice.getLocalIoTDevice();
        this.deviceInfoJson = b.j(aLIoTDevice.getLocalIoTDevice());
        saveDeviceState(aLIoTDevice.getDeviceState());
    }
}
