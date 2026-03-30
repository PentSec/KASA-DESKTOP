package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.light.AbstractLight;

/* JADX INFO: loaded from: classes7.dex */
public class GetLightParametersRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractLight.getLightParameters;
    }
}
