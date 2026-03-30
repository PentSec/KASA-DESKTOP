package com.tplink.libtapoiotnetwork.bean.lightstrip.result;

import com.google.gson.h;
import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesStateBean;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class LightStripDeviceRunningInfoResult extends DeviceRunningInfoResult {
    private transient boolean autoEnable;
    private transient String autoMode;
    private int brightness;

    @c("color_temp")
    private int colorTemp;
    private int hue;

    @c("lighting_effect")
    private LightingEffectData lightingEffectData;

    @c("music_rhythm_enable")
    private Boolean musicRhythmEnable;

    @c("music_rhythm_mode")
    private String musicRhythmMode;
    private int saturation;

    public LightStripDeviceRunningInfoResult(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        this.fwVer = thingDetail.getFwVer();
        this.f67956ip = thingDetail.getIp();
        this.nickname = thingSetting.getNickname();
        this.avatar = thingSetting.getAvatarUrl();
        this.longitude = thingSetting.getLongitude();
        Integer latitude = thingSetting.getLatitude();
        this.latitude = latitude;
        Integer num = this.longitude;
        this.hasSetLocationInfo = num != null && latitude != null && Math.abs(num.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
        Object obj = null;
        if (thingSetting.getDefaultStates() != null) {
            h defaultStates = thingSetting.getDefaultStates();
            String strJ = defaultStates.f().s("type").j();
            DefaultStatesStateBean defaultStatesStateBean = (DefaultStatesStateBean) b.a(defaultStates.f().s(DefaultStatesBean.KEY_STATE), DefaultStatesStateBean.class);
            h hVarS = defaultStates.f().s(DefaultStatesBean.KEY_RE_POWER_TYPE);
            this.defaultStates = new DefaultStatesBean(strJ, defaultStatesStateBean, hVarS != null ? hVarS.j() : null);
        }
        if (thingModel != null) {
            ThingProperty thingProperty = thingModel.getThingProperty("on");
            if (thingProperty != null) {
                Object reportedValue = thingShadowResult.getReportedValue(thingProperty);
                this.deviceOn = (reportedValue instanceof Boolean) && ((Boolean) reportedValue).booleanValue();
            }
            ThingProperty thingProperty2 = thingModel.getThingProperty(DefaultStatesBean.KEY_BRIGHTNESS);
            if (thingProperty2 != null) {
                Object reportedValue2 = thingShadowResult.getReportedValue(thingProperty2);
                this.brightness = reportedValue2 instanceof Number ? ((Number) reportedValue2).intValue() : 0;
            }
            ThingProperty thingProperty3 = thingModel.getThingProperty("hue");
            if (thingProperty3 != null) {
                Object reportedValue3 = thingShadowResult.getReportedValue(thingProperty3);
                this.hue = reportedValue3 instanceof Number ? ((Number) reportedValue3).intValue() : 0;
            }
            ThingProperty thingProperty4 = thingModel.getThingProperty("saturation");
            if (thingProperty4 != null) {
                Object reportedValue4 = thingShadowResult.getReportedValue(thingProperty4);
                this.saturation = reportedValue4 instanceof Number ? ((Number) reportedValue4).intValue() : 0;
            }
            ThingProperty thingProperty5 = thingModel.getThingProperty("color_temp");
            if (thingProperty5 != null) {
                Object reportedValue5 = thingShadowResult.getReportedValue(thingProperty5);
                this.colorTemp = reportedValue5 instanceof Number ? ((Number) reportedValue5).intValue() : 0;
            }
            ThingProperty thingProperty6 = thingModel.getThingProperty(CurrentSmartMode.AUTO_MODE);
            if (thingProperty6 != null) {
                Object reportedValue6 = thingShadowResult.getReportedValue(thingProperty6);
                this.autoEnable = (reportedValue6 instanceof Boolean) && ((Boolean) reportedValue6).booleanValue();
            }
            ThingProperty thingProperty7 = thingModel.getThingProperty("auto_mode");
            if (thingProperty7 != null) {
                this.autoMode = (String) thingShadowResult.getReportedValue(thingProperty7);
            }
            if (thingModel.getThingProperty("lighting_effect") != null) {
                if (thingShadowResult.getState() != null && thingShadowResult.getState().getReported() != null) {
                    obj = thingShadowResult.getState().getReported().get("lighting_effect");
                }
                this.lightingEffectData = LightingEffectData.resolveObject(obj);
            }
            ThingProperty thingProperty8 = thingModel.getThingProperty("music_rhythm_enable");
            if (thingProperty8 != null) {
                Object reportedValue7 = thingShadowResult.getReportedValue(thingProperty8);
                this.musicRhythmEnable = Boolean.valueOf((reportedValue7 instanceof Boolean) && ((Boolean) reportedValue7).booleanValue());
            }
            ThingProperty thingProperty9 = thingModel.getThingProperty("music_rhythm_mode");
            if (thingProperty9 != null) {
                this.musicRhythmMode = (String) thingShadowResult.getReportedValue(thingProperty9);
            }
        }
    }

    public String getAutoMode() {
        return this.autoMode;
    }

    public int getBrightness() {
        return this.brightness;
    }

    public int getColorTemp() {
        return this.colorTemp;
    }

    public int getHue() {
        return this.hue;
    }

    public LightingEffectData getLightingEffectData() {
        return this.lightingEffectData;
    }

    public String getMusicRhythmMode() {
        return this.musicRhythmMode;
    }

    public int getSaturation() {
        return this.saturation;
    }

    public boolean isAutoEnable() {
        return this.autoEnable;
    }

    public Boolean isMusicRhythmEnable() {
        return this.musicRhythmEnable;
    }

    public void setAutoEnable(boolean z11) {
        this.autoEnable = z11;
    }

    public void setAutoMode(String str) {
        this.autoMode = str;
    }

    public void setBrightness(int i11) {
        this.brightness = i11;
    }

    public void setColorTemp(int i11) {
        this.colorTemp = i11;
    }

    public void setHue(int i11) {
        this.hue = i11;
    }

    public void setLightingEffectData(LightingEffectData lightingEffectData) {
        this.lightingEffectData = lightingEffectData;
    }

    public void setMusicRhythmEnable(Boolean bool) {
        this.musicRhythmEnable = bool;
    }

    public void setMusicRhythmMode(String str) {
        this.musicRhythmMode = str;
    }

    public void setSaturation(int i11) {
        this.saturation = i11;
    }
}
