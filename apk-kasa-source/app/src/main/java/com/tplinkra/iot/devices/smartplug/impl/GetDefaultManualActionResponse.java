package com.tplinkra.iot.devices.smartplug.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;

/* JADX INFO: loaded from: classes7.dex */
public class GetDefaultManualActionResponse extends Response {
    private ManualAction manualAction;

    public ManualAction getManualAction() {
        return this.manualAction;
    }

    public void setManualAction(ManualAction manualAction) {
        this.manualAction = manualAction;
    }
}
