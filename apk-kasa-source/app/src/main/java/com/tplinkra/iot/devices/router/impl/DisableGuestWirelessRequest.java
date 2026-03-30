package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.router.AbstractRouter;

/* JADX INFO: loaded from: classes7.dex */
public class DisableGuestWirelessRequest extends Request {
    private String wirelessBand;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractRouter.disableGuestWireless;
    }

    public String getWirelessBand() {
        return this.wirelessBand;
    }

    public void setWirelessBand(String str) {
        this.wirelessBand = str;
    }
}
