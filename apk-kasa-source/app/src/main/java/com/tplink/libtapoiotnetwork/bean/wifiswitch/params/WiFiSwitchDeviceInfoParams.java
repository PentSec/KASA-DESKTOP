package com.tplink.libtapoiotnetwork.bean.wifiswitch.params;

import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import java.util.Map;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class WiFiSwitchDeviceInfoParams extends DeviceInfoParams {
    protected Integer brightness;

    @c("fan_sleep_mode_on")
    private Boolean fanSleepModeOn;

    @c("fan_speed_level")
    private Integer fanSpeedLevel;

    @c("smart_switch_state")
    private Boolean smartSwitchState;

    public WiFiSwitchDeviceInfoParams() {
    }

    public Integer getBrightness() {
        return this.brightness;
    }

    public Boolean getFanSleepModeOn() {
        return this.fanSleepModeOn;
    }

    public Integer getFanSpeedLevel() {
        return this.fanSpeedLevel;
    }

    public Boolean getSmartSwitchState() {
        return this.smartSwitchState;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public boolean isMatchThingModel(ThingModel thingModel) {
        return super.isMatchThingModel(thingModel);
    }

    public void setBrightness(Integer num) {
        this.brightness = num;
    }

    public void setFanSleepModeOn(Boolean bool) {
        this.fanSleepModeOn = bool;
    }

    public void setFanSpeedLevel(Integer num) {
        this.fanSpeedLevel = num;
    }

    public void setSmartSwitchState(Boolean bool) {
        this.smartSwitchState = bool;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public Map<String, Object> toMap(Map<String, Object> map) {
        Map<String, Object> map2 = super.toMap(map);
        Integer num = this.brightness;
        if (num != null) {
            map2.put(DefaultStatesBean.KEY_BRIGHTNESS, num);
        }
        Boolean bool = this.fanSleepModeOn;
        if (bool != null) {
            map2.put("sleep_mode", bool);
        }
        Integer num2 = this.fanSpeedLevel;
        if (num2 != null) {
            map2.put("speed_level", num2);
        }
        Boolean bool2 = this.smartSwitchState;
        if (bool2 != null) {
            map2.put("smart_switch_state", bool2);
        }
        return map2;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public ThingSetting toThingSetting() {
        ThingSetting thingSetting = super.toThingSetting();
        if (getDefaultStates() != null) {
            thingSetting.setDefaultStates(b.j(getDefaultStates()));
        }
        return thingSetting;
    }

    public WiFiSwitchDeviceInfoParams(String str) {
        setLocation(str);
    }

    public WiFiSwitchDeviceInfoParams(DefaultStatesBean defaultStatesBean) {
        setDefaultStates(defaultStatesBean);
    }

    public WiFiSwitchDeviceInfoParams(Boolean bool) {
        setDeviceOn(bool);
    }

    public WiFiSwitchDeviceInfoParams(String str, String str2) {
        super(str, str2);
    }

    public WiFiSwitchDeviceInfoParams(Integer num, Integer num2) {
        super(num, num2);
    }
}
