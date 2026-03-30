package com.tplink.libtapoiotnetwork.bean.bulb.params;

import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightEffectEnableBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import java.util.Map;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class BulbDeviceInfoParams extends DeviceInfoParams {
    private Boolean auto;

    @c("auto_mode")
    private String autoMode;
    private Integer brightness;

    @c("color_temp")
    private Integer colorTemp;

    @c("dynamic_light_effect_enable")
    private Boolean dynamicLightEffectEnable;

    @c("dynamic_light_effect_id")
    private String dynamicLightEffectId;
    private Integer hue;
    private Integer saturation;

    public BulbDeviceInfoParams() {
    }

    public Integer getBrightness() {
        return this.brightness;
    }

    public Integer getColorTemp() {
        return this.colorTemp;
    }

    public Boolean getDynamicLightEffectEnable() {
        return this.dynamicLightEffectEnable;
    }

    public String getDynamicLightEffectId() {
        return this.dynamicLightEffectId;
    }

    public Integer getHue() {
        return this.hue;
    }

    public Integer getSaturation() {
        return this.saturation;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public boolean isMatchThingModel(ThingModel thingModel) {
        return super.isMatchThingModel(thingModel) && thingModel.getThingProperty(DefaultStatesBean.KEY_BRIGHTNESS) != null;
    }

    public void setBrightness(Integer num) {
        this.brightness = num;
    }

    public void setColorTemp(Integer num) {
        this.colorTemp = num;
    }

    public void setDynamicLightEffectEnable(Boolean bool) {
        this.dynamicLightEffectEnable = bool;
    }

    public void setDynamicLightEffectId(String str) {
        this.dynamicLightEffectId = str;
    }

    public void setHue(Integer num) {
        this.hue = num;
    }

    public void setSaturation(Integer num) {
        this.saturation = num;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public Map<String, Object> toMap(Map<String, Object> map) {
        Map<String, Object> map2 = super.toMap(map);
        Integer num = this.brightness;
        if (num != null) {
            map2.put(DefaultStatesBean.KEY_BRIGHTNESS, num);
        }
        Integer num2 = this.colorTemp;
        if (num2 != null) {
            map2.put("color_temp", num2);
        }
        Integer num3 = this.hue;
        if (num3 != null) {
            map2.put("hue", num3);
        }
        Integer num4 = this.saturation;
        if (num4 != null) {
            map2.put("saturation", num4);
        }
        Boolean bool = this.auto;
        if (bool != null) {
            map2.put(CurrentSmartMode.AUTO_MODE, bool);
        }
        String str = this.autoMode;
        if (str != null) {
            map2.put("auto_mode", str);
        }
        Boolean bool2 = this.dynamicLightEffectEnable;
        if (bool2 != null) {
            map2.put("dynamic_light_effect_enable", bool2);
        }
        String str2 = this.dynamicLightEffectId;
        if (str2 != null) {
            map2.put("dynamic_light_effect_id", str2);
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

    public BulbDeviceInfoParams(String str, String str2) {
        super(str, str2);
    }

    public BulbDeviceInfoParams(Integer num, Integer num2) {
        super(num, num2);
    }

    public BulbDeviceInfoParams(DefaultStatesBean defaultStatesBean) {
        setDefaultStates(defaultStatesBean);
    }

    public BulbDeviceInfoParams(Boolean bool) {
        setDeviceOn(bool);
    }

    public BulbDeviceInfoParams(Integer num) {
        this.brightness = num;
    }

    public BulbDeviceInfoParams(Integer num, Integer num2, Integer num3, Integer num4) {
        this.brightness = num;
        this.hue = num2;
        this.saturation = num3;
        this.colorTemp = num4;
    }

    public BulbDeviceInfoParams(LightStateBean lightStateBean) {
        if (lightStateBean != null) {
            this.brightness = Integer.valueOf(lightStateBean.getBrightness());
            this.hue = Integer.valueOf(lightStateBean.getHue());
            this.saturation = Integer.valueOf(lightStateBean.getSaturation());
            this.colorTemp = Integer.valueOf(lightStateBean.getColorTemp());
        }
    }

    public BulbDeviceInfoParams(AutoLightBean autoLightBean) {
        if (autoLightBean != null) {
            this.auto = Boolean.valueOf(autoLightBean.isEnable());
            this.autoMode = autoLightBean.getMode();
        }
    }

    public BulbDeviceInfoParams(LightEffectEnableBean lightEffectEnableBean) {
        if (lightEffectEnableBean != null) {
            this.dynamicLightEffectEnable = Boolean.valueOf(lightEffectEnableBean.isEnable());
            this.dynamicLightEffectId = lightEffectEnableBean.getId();
        }
    }
}
