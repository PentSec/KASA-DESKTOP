package com.tplinkra.iot.devices.smartplug.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GetWeekdayRoutineResponse extends Response {
    private List<SmartMode> smartModeList;

    public List<SmartMode> getSmartModeList() {
        return this.smartModeList;
    }

    public void setSmartModeList(List<SmartMode> list) {
        this.smartModeList = list;
    }
}
