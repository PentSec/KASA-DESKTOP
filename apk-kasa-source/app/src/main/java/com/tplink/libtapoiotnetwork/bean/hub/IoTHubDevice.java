package com.tplink.libtapoiotnetwork.bean.hub;

import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.hub.params.HubDeviceParams;
import com.tplink.libtapoiotnetwork.bean.hub.result.HubDeviceRunningInfoResult;
import java.util.Map;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class IoTHubDevice extends LocalIoTBaseDevice {

    @c("in_alarm")
    private boolean inAlarm;

    @c("in_alarm_source")
    private String inAlarmSource;

    public IoTHubDevice() {
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public DeviceInfoParams getDeviceInfoParams() {
        HubDeviceParams hubDeviceParams = new HubDeviceParams();
        hubDeviceParams.setNickname(this.nickname);
        hubDeviceParams.setLocation(this.location);
        hubDeviceParams.setAvatar(this.avatar);
        hubDeviceParams.setDeviceOn(Boolean.valueOf(this.deviceOn));
        hubDeviceParams.setLongitude(this.longitude);
        hubDeviceParams.setLatitude(this.latitude);
        hubDeviceParams.setInAlarm(Boolean.valueOf(this.inAlarm));
        return hubDeviceParams;
    }

    public String getInAlarmSource() {
        return this.inAlarmSource;
    }

    public boolean isInAlarm() {
        return this.inAlarm;
    }

    public void setInAlarm(boolean z11) {
        this.inAlarm = z11;
    }

    public void setInAlarmSource(String str) {
        this.inAlarmSource = str;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceInfoParam(DeviceInfoParams deviceInfoParams) {
        super.updateDeviceInfoParam(deviceInfoParams);
        if (deviceInfoParams instanceof HubDeviceParams) {
            HubDeviceParams hubDeviceParams = (HubDeviceParams) deviceInfoParams;
            if (hubDeviceParams.getInAlarm() != null) {
                setInAlarm(hubDeviceParams.getInAlarm().booleanValue());
            }
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceRunningInfo(DeviceRunningInfoResult deviceRunningInfoResult, boolean z11) {
        super.updateDeviceRunningInfo(deviceRunningInfoResult, z11);
        if (deviceRunningInfoResult instanceof HubDeviceRunningInfoResult) {
            HubDeviceRunningInfoResult hubDeviceRunningInfoResult = (HubDeviceRunningInfoResult) deviceRunningInfoResult;
            this.inAlarm = hubDeviceRunningInfoResult.isInAlarm();
            this.inAlarmSource = hubDeviceRunningInfoResult.getInAlarmSource();
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceShadow(Map<String, Object> map) {
        super.updateDeviceShadow(map);
        if (map != null) {
            if (map.containsKey("in_alarm")) {
                Object obj = map.get("in_alarm");
                this.inAlarm = (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
            }
            if (map.containsKey("in_alarm_source")) {
                Object obj2 = map.get("in_alarm_source");
                this.inAlarmSource = obj2 instanceof String ? (String) obj2 : "";
            }
        }
    }

    public IoTHubDevice(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        this.deviceId = thingShadowResult.getThingName();
        this.type = thingDetail.getDeviceType();
        this.model = thingDetail.getModel();
        this.ssid = thingDetail.getSsid();
        this.mac = thingDetail.getMac();
        this.hwVer = thingDetail.getHwVer();
        this.hwId = thingDetail.getHwId();
        this.fwVer = thingDetail.getFwVer();
        this.fwId = thingDetail.getFwId();
        this.oemId = thingDetail.getOemId();
        this.f67954ip = thingDetail.getIp();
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
        this.specs = thingSetting.getSpecs();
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
}
