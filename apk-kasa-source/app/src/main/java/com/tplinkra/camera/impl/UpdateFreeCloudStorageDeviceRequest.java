package com.tplinkra.camera.impl;

import com.tplinkra.camera.model.FreeCloudStorageDevice;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateFreeCloudStorageDeviceRequest extends Request {
    private FreeCloudStorageDevice freeCloudStorageDevice;

    public FreeCloudStorageDevice getFreeCloudStorageDevice() {
        return this.freeCloudStorageDevice;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateFreeCloudStorageDevice";
    }

    public void setFreeCloudStorageDevice(FreeCloudStorageDevice freeCloudStorageDevice) {
        this.freeCloudStorageDevice = freeCloudStorageDevice;
    }
}
