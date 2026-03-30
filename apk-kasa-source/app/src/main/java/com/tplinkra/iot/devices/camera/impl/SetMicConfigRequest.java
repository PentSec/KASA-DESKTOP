package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetMicConfigRequest extends Request {
    private int volume;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setMicConfig;
    }

    public int getVolume() {
        return this.volume;
    }

    public void setVolume(int i11) {
        this.volume = i11;
    }
}
