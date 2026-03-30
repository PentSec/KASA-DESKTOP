package com.tplinkra.camera.impl;

import com.tplinkra.camera.model.CloudStorageEligibleDevice;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateCloudStorageEligibleDeviceResponse extends Response {
    private CloudStorageEligibleDevice cloudStorageEligibleDevice;

    public CloudStorageEligibleDevice getCloudStorageEligibleDevice() {
        return this.cloudStorageEligibleDevice;
    }

    public void setCloudStorageEligibleDevice(CloudStorageEligibleDevice cloudStorageEligibleDevice) {
        this.cloudStorageEligibleDevice = cloudStorageEligibleDevice;
    }
}
