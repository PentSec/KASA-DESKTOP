package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.device.model.CameraRegistry;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveCameraRegistryResponse extends Response {
    private CameraRegistry cameraRegistry;

    public CameraRegistry getCameraRegistry() {
        return this.cameraRegistry;
    }

    public void setCameraRegistry(CameraRegistry cameraRegistry) {
        this.cameraRegistry = cameraRegistry;
    }
}
