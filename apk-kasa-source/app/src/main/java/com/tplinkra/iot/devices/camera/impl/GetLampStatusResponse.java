package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetLampStatusResponse extends Response {
    private boolean isEnable;
    private int leftForceTime;

    public int getLeftForceTime() {
        return this.leftForceTime;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public void setEnable(boolean z11) {
        this.isEnable = z11;
    }

    public void setLeftForceTime(int i11) {
        this.leftForceTime = i11;
    }
}
