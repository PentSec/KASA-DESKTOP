package com.tplink.libtapoiotnetwork.bean.wifiswitch.params;

import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.Map;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class SwitchStripDeviceInfoParams extends WiFiSwitchDeviceInfoParams {

    @c("fan_sleep_mode_on")
    private Boolean fanSleepModeOn;

    @c("fan_speed_level")
    private Integer fanSpeedLevel;

    public SwitchStripDeviceInfoParams() {
    }

    @Override // com.tplink.libtapoiotnetwork.bean.wifiswitch.params.WiFiSwitchDeviceInfoParams
    public Boolean getFanSleepModeOn() {
        return this.fanSleepModeOn;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.wifiswitch.params.WiFiSwitchDeviceInfoParams
    public Integer getFanSpeedLevel() {
        return this.fanSpeedLevel;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.wifiswitch.params.WiFiSwitchDeviceInfoParams, com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public boolean isMatchThingModel(ThingModel thingModel) {
        return super.isMatchThingModel(thingModel);
    }

    @Override // com.tplink.libtapoiotnetwork.bean.wifiswitch.params.WiFiSwitchDeviceInfoParams
    public void setFanSleepModeOn(Boolean bool) {
        this.fanSleepModeOn = bool;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.wifiswitch.params.WiFiSwitchDeviceInfoParams
    public void setFanSpeedLevel(Integer num) {
        this.fanSpeedLevel = num;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.wifiswitch.params.WiFiSwitchDeviceInfoParams, com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public Map<String, Object> toMap(Map<String, Object> map) {
        Map<String, Object> map2 = super.toMap(map);
        Boolean bool = this.fanSleepModeOn;
        if (bool != null) {
            map2.put("sleep_mode", bool);
        }
        Integer num = this.fanSpeedLevel;
        if (num != null) {
            map2.put("speed_level", num);
        }
        return map2;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.wifiswitch.params.WiFiSwitchDeviceInfoParams, com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public ThingSetting toThingSetting() {
        ThingSetting thingSetting = super.toThingSetting();
        if (getDefaultStates() != null) {
            thingSetting.setDefaultStates(b.j(getDefaultStates()));
        }
        return thingSetting;
    }

    public SwitchStripDeviceInfoParams(String str) {
        setLocation(str);
    }

    public SwitchStripDeviceInfoParams(DefaultStatesBean defaultStatesBean) {
        setDefaultStates(defaultStatesBean);
    }

    public SwitchStripDeviceInfoParams(Boolean bool) {
        setDeviceOn(bool);
    }

    public SwitchStripDeviceInfoParams(String str, String str2) {
        super(str, str2);
    }

    public SwitchStripDeviceInfoParams(Integer num, Integer num2) {
        super(num, num2);
    }
}
