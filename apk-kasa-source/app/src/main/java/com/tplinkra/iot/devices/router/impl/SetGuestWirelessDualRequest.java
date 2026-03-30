package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.devices.router.AbstractRouter;

/* JADX INFO: loaded from: classes7.dex */
public class SetGuestWirelessDualRequest extends SetWirelessDualRequest {
    @Override // com.tplinkra.iot.devices.router.impl.SetWirelessDualRequest, com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractRouter.setGuestWirelessDual;
    }
}
