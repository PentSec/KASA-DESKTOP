package com.tplink.libtapoiotnetwork.bean.powerstrip;

import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.powerstrip.params.PowerStripDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.powerstrip.result.PowerStripDeviceRunningInfoResult;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.Map;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class IoTPowerStripDevice extends LocalIoTBaseDevice {
    private Integer brightness;

    @c("original_device_id")
    private String originalDeviceId;

    @c("overheat_status")
    private String overheatStatus;
    private Integer position;

    @c("slot_number")
    private Integer slotNumber;

    public IoTPowerStripDevice() {
    }

    public Integer getBrightness() {
        return this.brightness;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public DeviceInfoParams getDeviceInfoParams() {
        PowerStripDeviceInfoParams powerStripDeviceInfoParams = new PowerStripDeviceInfoParams();
        powerStripDeviceInfoParams.setNickname(this.nickname);
        powerStripDeviceInfoParams.setAvatar(this.avatar);
        powerStripDeviceInfoParams.setDeviceOn(Boolean.valueOf(this.deviceOn));
        powerStripDeviceInfoParams.setLongitude(this.longitude);
        powerStripDeviceInfoParams.setLatitude(this.latitude);
        powerStripDeviceInfoParams.setBrightness(this.brightness);
        powerStripDeviceInfoParams.setDefaultStates(this.defaultStates);
        return powerStripDeviceInfoParams;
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

    public void setOverheatStatus(String str) {
        this.overheatStatus = str;
    }

    public void setSlotNumber(Integer num) {
        this.slotNumber = num;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceInfoParam(DeviceInfoParams deviceInfoParams) {
        super.updateDeviceInfoParam(deviceInfoParams);
        if (deviceInfoParams instanceof PowerStripDeviceInfoParams) {
            PowerStripDeviceInfoParams powerStripDeviceInfoParams = (PowerStripDeviceInfoParams) deviceInfoParams;
            if (powerStripDeviceInfoParams.getBrightness() != null) {
                this.brightness = powerStripDeviceInfoParams.getBrightness();
            }
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceRunningInfo(DeviceRunningInfoResult deviceRunningInfoResult, boolean z11) {
        super.updateDeviceRunningInfo(deviceRunningInfoResult, z11);
        if (deviceRunningInfoResult instanceof PowerStripDeviceRunningInfoResult) {
            PowerStripDeviceRunningInfoResult powerStripDeviceRunningInfoResult = (PowerStripDeviceRunningInfoResult) deviceRunningInfoResult;
            this.brightness = powerStripDeviceRunningInfoResult.getBrightness();
            this.overheatStatus = powerStripDeviceRunningInfoResult.getOverheatStatus();
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceShadow(Map<String, Object> map) {
        super.updateDeviceShadow(map);
        if (map != null) {
            if (map.containsKey("on")) {
                Object obj = map.get("on");
                this.deviceOn = (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
            }
            if (map.containsKey(DefaultStatesBean.KEY_BRIGHTNESS)) {
                Object obj2 = map.get(DefaultStatesBean.KEY_BRIGHTNESS);
                this.brightness = Integer.valueOf(obj2 instanceof Number ? ((Number) obj2).intValue() : 0);
            }
            if (map.containsKey("overheat_status")) {
                Object obj3 = map.get("overheat_status");
                this.overheatStatus = obj3 instanceof String ? (String) obj3 : "normal";
            }
        }
    }

    public IoTPowerStripDevice(String str, String str2, String str3) {
        this.nickname = str;
        this.avatar = str2;
        this.type = str3;
    }

    public IoTPowerStripDevice(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        this.deviceId = thingShadowResult.getThingName();
        if ("plug.powerstrip.sub-bulb".equals(thingDetail.getCategory())) {
            this.type = EnumDeviceType.TAPO_BULB.getDeviceType();
        } else {
            this.type = thingDetail.getDeviceType();
        }
        this.model = thingDetail.getModel();
        this.ssid = thingDetail.getSsid();
        this.mac = thingDetail.getMac();
        this.hwVer = thingDetail.getHwVer();
        this.hwId = thingDetail.getHwId();
        this.fwVer = thingDetail.getFwVer();
        this.fwId = thingDetail.getFwId();
        this.oemId = thingDetail.getOemId();
        this.f67954ip = thingDetail.getIp();
        this.originalDeviceId = thingDetail.getOriginalThingName();
        this.slotNumber = Integer.valueOf(thingDetail.getSlotNumber());
        this.position = Integer.valueOf(thingDetail.getPosition());
        this.nickname = thingSetting.getNickname();
        this.avatar = thingSetting.getAvatarUrl();
        this.longitude = thingSetting.getLongitude();
        Integer latitude = thingSetting.getLatitude();
        this.latitude = latitude;
        Integer num = this.longitude;
        this.hasSetLocationInfo = num != null && latitude != null && Math.abs(num.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
        this.timeDiff = thingSetting.getTimeDiff().intValue();
        this.region = thingSetting.getRegion();
        this.lang = thingSetting.getLang();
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
            ThingProperty thingProperty3 = thingModel.getThingProperty("overheat_status");
            if (thingProperty3 != null) {
                Object reportedValue3 = thingShadowResult.getReportedValue(thingProperty3);
                this.overheatStatus = reportedValue3 instanceof String ? (String) reportedValue3 : "normal";
            }
        }
    }
}
