package com.tplink.libtapoiotnetwork.bean.hub.result;

import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class HubDeviceRunningInfoResult extends DeviceRunningInfoResult {

    @c("in_alarm")
    private boolean inAlarm;

    @c("in_alarm_source")
    private String inAlarmSource;

    @c("led_enable")
    @Deprecated
    private boolean ledEnable;

    public HubDeviceRunningInfoResult(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        this.fwVer = thingDetail.getFwVer();
        this.f67956ip = thingDetail.getIp();
        this.nickname = thingSetting.getNickname();
        this.avatar = thingSetting.getAvatarUrl();
        this.longitude = thingSetting.getLongitude();
        Integer latitude = thingSetting.getLatitude();
        this.latitude = latitude;
        Integer num = this.longitude;
        this.hasSetLocationInfo = num != null && latitude != null && Math.abs(num.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
        if (thingModel != null) {
            ThingProperty thingProperty = thingModel.getThingProperty("in_alarm");
            if (thingProperty != null) {
                Object reportedValue = thingShadowResult.getReportedValue(thingProperty);
                this.inAlarm = (reportedValue instanceof Boolean) && ((Boolean) reportedValue).booleanValue();
            }
            ThingProperty thingProperty2 = thingModel.getThingProperty("in_alarm_source");
            if (thingProperty2 != null) {
                Object reportedValue2 = thingShadowResult.getReportedValue(thingProperty2);
                this.inAlarmSource = reportedValue2 instanceof String ? (String) reportedValue2 : "";
            }
        }
    }

    public String getInAlarmSource() {
        return this.inAlarmSource;
    }

    public boolean isInAlarm() {
        return this.inAlarm;
    }

    public boolean isLedEnable() {
        return this.ledEnable;
    }

    public void setInAlarm(boolean z11) {
        this.inAlarm = z11;
    }

    public void setInAlarmSource(String str) {
        this.inAlarmSource = str;
    }

    public void setLedEnable(boolean z11) {
        this.ledEnable = z11;
    }
}
