package com.tplink.libtapoiotnetwork.bean.powerstrip.params;

import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class PowerStripDeviceInfoParams extends DeviceInfoParams {
    private Integer brightness;

    public PowerStripDeviceInfoParams() {
    }

    public Integer getBrightness() {
        return this.brightness;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public boolean isMatchThingModel(ThingModel thingModel) {
        return super.isMatchThingModel(thingModel);
    }

    public void setBrightness(Integer num) {
        this.brightness = num;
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
            thingSetting.setDefaultStates(getDefaultStates().toJsonTree());
        }
        return thingSetting;
    }

    public PowerStripDeviceInfoParams(String str, String str2) {
        super(str, str2);
    }

    public PowerStripDeviceInfoParams(Integer num, Integer num2) {
        super(num, num2);
    }

    public PowerStripDeviceInfoParams(DefaultStatesBean defaultStatesBean) {
        setDefaultStates(defaultStatesBean);
    }

    public PowerStripDeviceInfoParams(Boolean bool) {
        setDeviceOn(bool);
    }

    public PowerStripDeviceInfoParams(Integer num) {
        this.brightness = num;
    }

    public PowerStripDeviceInfoParams(String str) {
        setLocation(str);
    }
}
