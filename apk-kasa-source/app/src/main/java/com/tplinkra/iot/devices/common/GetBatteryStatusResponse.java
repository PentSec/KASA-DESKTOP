package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.camera.impl.CameraChargeMode;
import com.tplinkra.iot.devices.camera.impl.CameraPowerMode;

/* JADX INFO: loaded from: classes7.dex */
public class GetBatteryStatusResponse extends Response {
    private Integer batteryLevel;
    private CameraChargeMode chargeMode;
    private CameraPowerMode powerMode;

    public Integer getBatteryLevel() {
        return this.batteryLevel;
    }

    public CameraChargeMode getChargeMode() {
        return this.chargeMode;
    }

    public CameraPowerMode getPowerMode() {
        return this.powerMode;
    }

    public void setBatteryLevel(Integer num) {
        this.batteryLevel = num;
    }

    public void setChargeMode(CameraChargeMode cameraChargeMode) {
        this.chargeMode = cameraChargeMode;
    }

    public void setPowerMode(CameraPowerMode cameraPowerMode) {
        this.powerMode = cameraPowerMode;
    }
}
