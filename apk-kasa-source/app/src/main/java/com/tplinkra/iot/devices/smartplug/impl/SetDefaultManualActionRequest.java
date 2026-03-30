package com.tplinkra.iot.devices.smartplug.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;

/* JADX INFO: loaded from: classes7.dex */
public class SetDefaultManualActionRequest extends Request {
    private ManualAction manualAction;

    public ManualAction getManualAction() {
        return this.manualAction;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartPlug.setDefaultManualAction;
    }

    public void setManualAction(ManualAction manualAction) {
        this.manualAction = manualAction;
    }
}
