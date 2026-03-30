package com.tplinkra.iot.devices.siren.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.siren.AbstractSiren;

/* JADX INFO: loaded from: classes7.dex */
public class GetSirenConfigRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSiren.getSirenConfig;
    }
}
