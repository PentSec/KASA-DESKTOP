package com.tplinkra.camera.impl;

import com.tplinkra.camera.model.FreeCloudStorageDevice;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes4.dex */
public class RetrieveFreeCloudStorageDeviceResponse extends Response {
    private FreeCloudStorageDevice freeCloudStorageDevice;

    public FreeCloudStorageDevice getFreeCloudStorageDevice() {
        return this.freeCloudStorageDevice;
    }

    public void setFreeCloudStorageDevice(FreeCloudStorageDevice freeCloudStorageDevice) {
        this.freeCloudStorageDevice = freeCloudStorageDevice;
    }
}
