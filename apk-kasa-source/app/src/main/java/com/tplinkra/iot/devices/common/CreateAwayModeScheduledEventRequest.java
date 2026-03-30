package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class CreateAwayModeScheduledEventRequest extends Request {
    private Schedule awayModeSchedule;

    public Schedule getAwayModeSchedule() {
        return this.awayModeSchedule;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createAwayModeScheduledEvent";
    }

    public void setAwayModeSchedule(Schedule schedule) {
        this.awayModeSchedule = schedule;
    }
}
