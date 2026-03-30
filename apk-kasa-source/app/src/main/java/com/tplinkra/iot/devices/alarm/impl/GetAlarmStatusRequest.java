package com.tplinkra.iot.devices.alarm.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.alarm.AbstractAlarm;

/* JADX INFO: loaded from: classes7.dex */
public class GetAlarmStatusRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAlarm.getAlarmStatus;
    }
}
