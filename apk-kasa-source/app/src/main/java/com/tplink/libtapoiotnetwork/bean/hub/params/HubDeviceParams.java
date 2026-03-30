package com.tplink.libtapoiotnetwork.bean.hub.params;

import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import java.util.Map;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class HubDeviceParams extends DeviceInfoParams {

    @c("in_alarm")
    private Boolean inAlarm;

    public Boolean getInAlarm() {
        return this.inAlarm;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public boolean isMatchThingModel(ThingModel thingModel) {
        return (thingModel == null || thingModel.getThingProperty("in_alarm") == null) ? false : true;
    }

    public void setInAlarm(Boolean bool) {
        this.inAlarm = bool;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public Map<String, Object> toMap() {
        Map<String, Object> map = super.toMap();
        Boolean bool = this.inAlarm;
        if (bool != null) {
            map.put("in_alarm", bool);
        }
        return map;
    }
}
