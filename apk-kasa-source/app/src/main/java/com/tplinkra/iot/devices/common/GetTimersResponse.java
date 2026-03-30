package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GetTimersResponse extends Response {
    List<Timer> timers;

    public List<Timer> getTimers() {
        return this.timers;
    }

    public void setTimers(List<Timer> list) {
        this.timers = list;
    }
}
