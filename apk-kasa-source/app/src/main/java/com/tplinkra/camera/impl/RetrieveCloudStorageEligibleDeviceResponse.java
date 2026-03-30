package com.tplinkra.camera.impl;

import com.tplinkra.camera.model.CloudStorageEligibilityInfo;
import com.tplinkra.camera.model.CloudStorageEligibleDevice;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes4.dex */
public class RetrieveCloudStorageEligibleDeviceResponse extends Response {
    private CloudStorageEligibilityInfo cloudStorageEligibilityInfo;
    private CloudStorageEligibleDevice cloudStorageEligibleDevice;

    public CloudStorageEligibilityInfo getCloudStorageEligibilityInfo() {
        return this.cloudStorageEligibilityInfo;
    }

    public CloudStorageEligibleDevice getCloudStorageEligibleDevice() {
        return this.cloudStorageEligibleDevice;
    }

    public void setCloudStorageEligibilityInfo(CloudStorageEligibilityInfo cloudStorageEligibilityInfo) {
        this.cloudStorageEligibilityInfo = cloudStorageEligibilityInfo;
    }

    public void setCloudStorageEligibleDevice(CloudStorageEligibleDevice cloudStorageEligibleDevice) {
        this.cloudStorageEligibleDevice = cloudStorageEligibleDevice;
    }
}
