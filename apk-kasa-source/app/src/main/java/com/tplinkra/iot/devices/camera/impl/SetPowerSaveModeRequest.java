package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetPowerSaveModeRequest extends Request {
    private PowerSaveModeType powerSaveModeType;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setPowerSaveMode;
    }

    public PowerSaveModeType getPowerSaveModeType() {
        return this.powerSaveModeType;
    }

    public void setPowerSaveModeType(PowerSaveModeType powerSaveModeType) {
        this.powerSaveModeType = powerSaveModeType;
    }
}
