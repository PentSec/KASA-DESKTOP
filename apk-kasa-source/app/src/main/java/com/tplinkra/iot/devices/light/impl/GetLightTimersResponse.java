package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.light.model.LightTimer;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GetLightTimersResponse extends Response {
    private List<LightTimer> timers;

    public List<LightTimer> getTimers() {
        return this.timers;
    }

    public void setTimers(List<LightTimer> list) {
        this.timers = list;
    }
}
