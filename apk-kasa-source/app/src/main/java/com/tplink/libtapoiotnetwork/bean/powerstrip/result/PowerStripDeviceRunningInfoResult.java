package com.tplink.libtapoiotnetwork.bean.powerstrip.result;

import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class PowerStripDeviceRunningInfoResult extends DeviceRunningInfoResult {
    private Integer brightness;

    @c("original_device_id")
    private String originalDeviceId;

    @c("overheat_status")
    private String overheatStatus;
    private Integer position;

    @c("slot_number")
    private Integer slotNumber;

    public PowerStripDeviceRunningInfoResult() {
    }

    public Integer getBrightness() {
        return this.brightness;
    }

    public String getOriginalDeviceId() {
        return this.originalDeviceId;
    }

    public String getOverheatStatus() {
        return this.overheatStatus;
    }

    public Integer getPosition() {
        return this.position;
    }

    public Integer getSlotNumber() {
        return this.slotNumber;
    }

    public void setBrightness(Integer num) {
        this.brightness = num;
    }

    public PowerStripDeviceRunningInfoResult(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        this.fwVer = thingDetail.getFwVer();
        this.f67956ip = thingDetail.getIp();
        this.nickname = thingSetting.getNickname();
        this.avatar = thingSetting.getAvatarUrl();
        this.longitude = thingSetting.getLongitude();
        Integer latitude = thingSetting.getLatitude();
        this.latitude = latitude;
        Integer num = this.longitude;
        this.hasSetLocationInfo = num != null && latitude != null && Math.abs(num.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
        this.defaultStates = (DefaultStatesBean) b.a(thingSetting.getDefaultStates(), DefaultStatesBean.class);
        if (thingModel != null) {
            ThingProperty thingProperty = thingModel.getThingProperty("on");
            if (thingProperty != null) {
                Object reportedValue = thingShadowResult.getReportedValue(thingProperty);
                this.deviceOn = (reportedValue instanceof Boolean) && ((Boolean) reportedValue).booleanValue();
            }
            ThingProperty thingProperty2 = thingModel.getThingProperty(DefaultStatesBean.KEY_BRIGHTNESS);
            if (thingProperty2 != null) {
                Object reportedValue2 = thingShadowResult.getReportedValue(thingProperty2);
                this.brightness = Integer.valueOf(reportedValue2 instanceof Number ? ((Number) reportedValue2).intValue() : 0);
            }
            ThingProperty thingProperty3 = thingModel.getThingProperty("original_device_id");
            if (thingProperty3 != null) {
                this.originalDeviceId = (String) thingShadowResult.getReportedValue(thingProperty3);
            }
            ThingProperty thingProperty4 = thingModel.getThingProperty("position");
            if (thingProperty4 != null) {
                Object reportedValue3 = thingShadowResult.getReportedValue(thingProperty4);
                this.position = Integer.valueOf(reportedValue3 instanceof Number ? ((Number) reportedValue3).intValue() : 0);
            }
            ThingProperty thingProperty5 = thingModel.getThingProperty("slot_number");
            if (thingProperty5 != null) {
                Object reportedValue4 = thingShadowResult.getReportedValue(thingProperty5);
                this.slotNumber = Integer.valueOf(reportedValue4 instanceof Number ? ((Number) reportedValue4).intValue() : 0);
            }
            ThingProperty thingProperty6 = thingModel.getThingProperty("overheat_status");
            if (thingProperty6 != null) {
                Object reportedValue5 = thingShadowResult.getReportedValue(thingProperty6);
                this.overheatStatus = reportedValue5 instanceof String ? (String) reportedValue5 : "normal";
            }
        }
    }
}
