package com.tplinkra.iot.devices.slot.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.slot.Slots;

/* JADX INFO: loaded from: classes7.dex */
public class GetSlotsInfoRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return Slots.getSlotsInfo;
    }
}
