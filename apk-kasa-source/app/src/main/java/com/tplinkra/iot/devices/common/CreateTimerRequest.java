package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class CreateTimerRequest extends Request {
    private Timer timer;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createTimer";
    }

    public Timer getTimer() {
        return this.timer;
    }

    public void setTimer(Timer timer) {
        this.timer = timer;
    }
}
