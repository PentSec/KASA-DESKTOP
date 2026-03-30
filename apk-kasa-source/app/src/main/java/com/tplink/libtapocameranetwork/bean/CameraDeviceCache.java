package com.tplink.libtapocameranetwork.bean;

import com.google.android.gms.common.internal.ImagesContract;
import com.tplink.libbasenetwork.base.a;
import com.tplink.libcloud.bean.TCDeviceBean;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CameraDeviceCache extends a {

    @c(ImagesContract.LOCAL)
    private CameraBasicInfo cameraBasicInfo;
    private boolean isSupportChangeHLQ;

    public CameraDeviceCache() {
        this.isSupportChangeHLQ = false;
    }

    public CameraBasicInfo getCameraBasicInfo() {
        return this.cameraBasicInfo;
    }

    public boolean isSupportChangeHLQ() {
        return this.isSupportChangeHLQ;
    }

    public void setCameraBasicInfo(CameraBasicInfo cameraBasicInfo) {
        this.cameraBasicInfo = cameraBasicInfo;
    }

    public void setSupportChangeHLQ(boolean z11) {
        this.isSupportChangeHLQ = z11;
    }

    public CameraDeviceCache(ALCameraDevice aLCameraDevice) {
        this.isSupportChangeHLQ = false;
        TCDeviceBean cloudCameraDevice = aLCameraDevice.getCloudCameraDevice();
        if (cloudCameraDevice != null) {
            this.cloudIoTDevice = cloudCameraDevice.getDeviceInfo();
        }
        if (aLCameraDevice.getThingDevice() != null) {
            this.thingDevice = aLCameraDevice.getThingDevice();
        }
        this.cameraBasicInfo = aLCameraDevice.getCameraBasicInfo();
        this.isSupportChangeHLQ = aLCameraDevice.isSupportChangeHLQ();
        saveDeviceState(aLCameraDevice.getDeviceState());
    }
}
