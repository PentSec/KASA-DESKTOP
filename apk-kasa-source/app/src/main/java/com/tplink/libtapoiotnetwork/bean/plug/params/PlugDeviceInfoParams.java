package com.tplink.libtapoiotnetwork.bean.plug.params;

import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import java.util.Map;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class PlugDeviceInfoParams extends DeviceInfoParams {
    private Integer brightness;

    @c("led_enable")
    private Boolean ledEnable;

    public PlugDeviceInfoParams() {
    }

    public Integer getBrightness() {
        return this.brightness;
    }

    public Boolean getLedEnable() {
        return this.ledEnable;
    }

    public void setBrightness(Integer num) {
        this.brightness = num;
    }

    public void setLedEnable(Boolean bool) {
        this.ledEnable = bool;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public Map<String, Object> toMap(Map<String, Object> map) {
        Map<String, Object> map2 = super.toMap(map);
        Integer num = this.brightness;
        if (num != null) {
            map2.put(DefaultStatesBean.KEY_BRIGHTNESS, num);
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

    public PlugDeviceInfoParams(String str) {
        setLocation(str);
    }

    public PlugDeviceInfoParams(DefaultStatesBean defaultStatesBean) {
        setDefaultStates(defaultStatesBean);
    }

    public PlugDeviceInfoParams(Boolean bool) {
        setDeviceOn(bool);
    }

    public PlugDeviceInfoParams(String str, String str2) {
        super(str, str2);
    }

    public PlugDeviceInfoParams(Integer num, Integer num2) {
        super(num, num2);
    }
}
