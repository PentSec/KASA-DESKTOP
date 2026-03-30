package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.camera.SpotlightTime;

/* JADX INFO: loaded from: classes7.dex */
public class GetForceLampTimeResponse extends Response {
    private SpotlightTime value;

    public SpotlightTime getValue() {
        return this.value;
    }

    public void setValue(SpotlightTime spotlightTime) {
        this.value = spotlightTime;
    }
}
