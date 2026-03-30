package com.tplink.libtpnetwork.robotnetwork.bean;

import com.google.android.gms.common.internal.ImagesContract;
import com.tplink.libbasenetwork.base.a;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class RobotDeviceCache extends a {

    @c(ImagesContract.LOCAL)
    private RobotBaseDeviceInfo baseDeviceInfo;

    public RobotDeviceCache() {
    }

    public RobotBaseDeviceInfo getRobotBaseDeviceInfo() {
        return this.baseDeviceInfo;
    }

    public RobotDeviceCache(ALRobotDevice aLRobotDevice) {
        if (aLRobotDevice.getCloudIoTDevice() != null) {
            this.cloudIoTDevice = aLRobotDevice.getCloudIoTDevice().getDeviceInfo();
        }
        if (aLRobotDevice.getThingDevice() != null) {
            this.thingDevice = aLRobotDevice.getThingDevice();
        }
        this.baseDeviceInfo = aLRobotDevice.getRobotBaseDeviceInfo();
        saveDeviceState(aLRobotDevice.getDeviceState());
    }
}
