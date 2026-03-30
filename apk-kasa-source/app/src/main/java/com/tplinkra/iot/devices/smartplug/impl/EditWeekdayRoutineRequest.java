package com.tplinkra.iot.devices.smartplug.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;

/* JADX INFO: loaded from: classes7.dex */
public class EditWeekdayRoutineRequest extends Request {
    private SmartMode smartMode;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartPlug.editWeekdayRoutine;
    }

    public SmartMode getSmartMode() {
        return this.smartMode;
    }

    public void setSmartMode(SmartMode smartMode) {
        this.smartMode = smartMode;
    }
}
