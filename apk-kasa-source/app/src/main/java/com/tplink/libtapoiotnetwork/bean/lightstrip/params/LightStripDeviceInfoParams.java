package com.tplink.libtapoiotnetwork.bean.lightstrip.params;

import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import java.util.Map;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class LightStripDeviceInfoParams extends DeviceInfoParams {
    private Boolean auto;

    @c("auto_mode")
    private String autoMode;
    private Integer brightness;

    @c("color_temp")
    private Integer colorTemp;
    private Integer hue;

    @c("lighting_effect")
    private LightingEffectData lightingEffect;

    @c("music_rhythm_enable")
    private Boolean musicRhythmEnable;

    @c("music_rhythm_mode")
    private String musicRhythmMode;
    private Integer saturation;

    public LightStripDeviceInfoParams() {
    }

    public Boolean getAuto() {
        return this.auto;
    }

    public String getAutoMode() {
        return this.autoMode;
    }

    public Integer getBrightness() {
        return this.brightness;
    }

    public Integer getColorTemp() {
        return this.colorTemp;
    }

    public Integer getHue() {
        return this.hue;
    }

    public LightingEffectData getLightingEffect() {
        return this.lightingEffect;
    }

    public String getMusicRhythmMode() {
        return this.musicRhythmMode;
    }

    public Integer getSaturation() {
        return this.saturation;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public boolean isMatchThingModel(ThingModel thingModel) {
        return super.isMatchThingModel(thingModel) && thingModel.getThingProperty(DefaultStatesBean.KEY_BRIGHTNESS) != null;
    }

    public Boolean isMusicRhythmEnable() {
        return this.musicRhythmEnable;
    }

    public void setAuto(Boolean bool) {
        this.auto = bool;
    }

    public void setAutoMode(String str) {
        this.autoMode = str;
    }

    public void setBrightness(Integer num) {
        this.brightness = num;
    }

    public void setColorTemp(Integer num) {
        this.colorTemp = num;
    }

    public void setHue(Integer num) {
        this.hue = num;
    }

    public void setLightingEffect(LightingEffectData lightingEffectData) {
        this.lightingEffect = lightingEffectData;
    }

    public void setMusicRhythmEnable(Boolean bool) {
        this.musicRhythmEnable = bool;
    }

    public void setMusicRhythmMode(String str) {
        this.musicRhythmMode = str;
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
        Integer num2 = this.hue;
        if (num2 != null) {
            map2.put("hue", num2);
        }
        Integer num3 = this.saturation;
        if (num3 != null) {
            map2.put("saturation", num3);
        }
        Integer num4 = this.colorTemp;
        if (num4 != null) {
            map2.put("color_temp", num4);
        }
        LightingEffectData lightingEffectData = this.lightingEffect;
        if (lightingEffectData != null) {
            map2.put("lighting_effect", lightingEffectData);
        }
        Boolean bool = this.auto;
        if (bool != null) {
            map2.put(CurrentSmartMode.AUTO_MODE, bool);
        }
        String str = this.autoMode;
        if (str != null) {
            map2.put("auto_mode", str);
        }
        Boolean bool2 = this.musicRhythmEnable;
        if (bool2 != null) {
            map2.put("music_rhythm_enable", bool2);
        }
        String str2 = this.musicRhythmMode;
        if (str2 != null) {
            map2.put("music_rhythm_mode", str2);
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

    public LightStripDeviceInfoParams(Boolean bool) {
        setDeviceOn(bool);
    }

    public LightStripDeviceInfoParams(Integer num) {
        this.brightness = num;
    }

    public LightStripDeviceInfoParams(LightStateBean lightStateBean) {
        if (lightStateBean != null) {
            this.hue = Integer.valueOf(lightStateBean.getHue());
            this.saturation = Integer.valueOf(lightStateBean.getSaturation());
            this.brightness = Integer.valueOf(lightStateBean.getBrightness());
            this.colorTemp = Integer.valueOf(lightStateBean.getColorTemp());
        }
    }

    public LightStripDeviceInfoParams(AutoLightBean autoLightBean) {
        if (autoLightBean != null) {
            this.auto = Boolean.valueOf(autoLightBean.isEnable());
            this.autoMode = autoLightBean.getMode();
        }
    }

    public LightStripDeviceInfoParams(DefaultStatesBean defaultStatesBean) {
        setDefaultStates(defaultStatesBean);
    }

    public LightStripDeviceInfoParams(LightingEffectData lightingEffectData) {
        this.lightingEffect = lightingEffectData;
    }
}
