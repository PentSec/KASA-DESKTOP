package com.tplink.libtpnetwork.IoTNetwork.bean.plug.result;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class LedInfoSetResult {

    @c("led_status")
    private boolean ledStatus;

    @c("night_mode")
    private LedNightModeBean nightMode;

    public LedNightModeBean getNightMode() {
        return this.nightMode;
    }

    public boolean isLedStatus() {
        return this.ledStatus;
    }

    public void setLedStatus(boolean z11) {
        this.ledStatus = z11;
    }

    public void setNightMode(LedNightModeBean ledNightModeBean) {
        this.nightMode = ledNightModeBean;
    }
}
