package com.tplink.libtapoiotnetwork.bean.lightstrip;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.h;
import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightStripDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtapoiotnetwork.bean.lightstrip.result.LightStripDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import java.util.Map;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class IoTLightStripDevice extends LocalIoTBaseDevice {
    private transient boolean autoEnable;
    private transient String autoMode;
    private int brightness;

    @c("color_temp")
    private int colorTemp;

    @Nullable
    @c("color_temp_range")
    private int[] colorTempRange;
    private int hue;

    @Nullable
    @c("lighting_effect")
    private LightingEffectData lightingEffectData;

    @c("music_rhythm_enable")
    private Boolean musicRhythmEnable;

    @Nullable
    @c("music_rhythm_mode")
    private String musicRhythmMode;
    private int saturation;
    private transient int segments;

    public IoTLightStripDevice() {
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

    @Nullable
    public int[] getColorTempRange() {
        return this.colorTempRange;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public DeviceInfoParams getDeviceInfoParams() {
        LightStripDeviceInfoParams lightStripDeviceInfoParams = new LightStripDeviceInfoParams();
        lightStripDeviceInfoParams.setNickname(this.nickname);
        lightStripDeviceInfoParams.setAvatar(this.avatar);
        lightStripDeviceInfoParams.setDeviceOn(Boolean.valueOf(this.deviceOn));
        lightStripDeviceInfoParams.setLongitude(this.longitude);
        lightStripDeviceInfoParams.setLatitude(this.latitude);
        lightStripDeviceInfoParams.setBrightness(Integer.valueOf(this.brightness));
        lightStripDeviceInfoParams.setSaturation(Integer.valueOf(this.saturation));
        lightStripDeviceInfoParams.setHue(Integer.valueOf(this.hue));
        lightStripDeviceInfoParams.setColorTemp(Integer.valueOf(this.colorTemp));
        lightStripDeviceInfoParams.setDefaultStates(this.defaultStates);
        lightStripDeviceInfoParams.setLightingEffect(this.lightingEffectData);
        lightStripDeviceInfoParams.setMusicRhythmEnable(this.musicRhythmEnable);
        lightStripDeviceInfoParams.setMusicRhythmMode(this.musicRhythmMode);
        return lightStripDeviceInfoParams;
    }

    public int getHue() {
        return this.hue;
    }

    public int getLightingEffectBrightness() {
        Integer num;
        LightingEffectData lightingEffectData = this.lightingEffectData;
        if (lightingEffectData == null || (num = lightingEffectData.brightness) == null) {
            return 100;
        }
        return num.intValue();
    }

    @Nullable
    public LightingEffectData getLightingEffectData() {
        return this.lightingEffectData;
    }

    @Nullable
    public String getMusicRhythmMode() {
        return this.musicRhythmMode;
    }

    public int getSaturation() {
        return this.saturation;
    }

    public int getSegments() {
        return this.segments;
    }

    public boolean isAutoEnable() {
        return this.autoEnable;
    }

    public boolean isLightingEffectEnabled() {
        Integer num;
        LightingEffectData lightingEffectData = this.lightingEffectData;
        return (lightingEffectData == null || (num = lightingEffectData.enable) == null || num.intValue() != 1 || TextUtils.isEmpty(this.lightingEffectData.f67957id) || this.lightingEffectData.isGoogleLightingEffect()) ? false : true;
    }

    public Boolean isMusicRhythmEnable() {
        return this.musicRhythmEnable;
    }

    public boolean isV1MusicRhythmEnableComponent() {
        return getComponentVersion(EnumIoTComponent.MUSIC_RHYTHM) == 1;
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

    public void setColorTempRange(@Nullable int[] iArr) {
        this.colorTempRange = iArr;
    }

    public void setHue(int i11) {
        this.hue = i11;
    }

    public void setLightingEffectData(@Nullable LightingEffectData lightingEffectData) {
        this.lightingEffectData = lightingEffectData;
    }

    public void setMusicRhythmEnable(Boolean bool) {
        this.musicRhythmEnable = bool;
    }

    public void setMusicRhythmMode(@Nullable String str) {
        this.musicRhythmMode = str;
    }

    public void setSaturation(int i11) {
        this.saturation = i11;
    }

    public void setSegments(int i11) {
        this.segments = i11;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceInfoParam(DeviceInfoParams deviceInfoParams) {
        super.updateDeviceInfoParam(deviceInfoParams);
        if (deviceInfoParams instanceof LightStripDeviceInfoParams) {
            LightStripDeviceInfoParams lightStripDeviceInfoParams = (LightStripDeviceInfoParams) deviceInfoParams;
            if (lightStripDeviceInfoParams.getBrightness() != null) {
                this.brightness = lightStripDeviceInfoParams.getBrightness().intValue();
            }
            if (lightStripDeviceInfoParams.getHue() != null) {
                this.hue = lightStripDeviceInfoParams.getHue().intValue();
            }
            if (lightStripDeviceInfoParams.getSaturation() != null) {
                this.saturation = lightStripDeviceInfoParams.getSaturation().intValue();
            }
            if (lightStripDeviceInfoParams.getColorTemp() != null) {
                this.colorTemp = lightStripDeviceInfoParams.getColorTemp().intValue();
            }
            if (lightStripDeviceInfoParams.getLightingEffect() != null) {
                this.lightingEffectData = lightStripDeviceInfoParams.getLightingEffect();
            }
            if (lightStripDeviceInfoParams.isMusicRhythmEnable() != null) {
                this.musicRhythmEnable = lightStripDeviceInfoParams.isMusicRhythmEnable();
            }
            if (lightStripDeviceInfoParams.getMusicRhythmMode() != null) {
                this.musicRhythmMode = lightStripDeviceInfoParams.getMusicRhythmMode();
            }
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceRunningInfo(DeviceRunningInfoResult deviceRunningInfoResult, boolean z11) {
        Integer num;
        LightingEffectData lightingEffectData;
        super.updateDeviceRunningInfo(deviceRunningInfoResult, z11);
        if (deviceRunningInfoResult instanceof LightStripDeviceRunningInfoResult) {
            LightStripDeviceRunningInfoResult lightStripDeviceRunningInfoResult = (LightStripDeviceRunningInfoResult) deviceRunningInfoResult;
            this.brightness = lightStripDeviceRunningInfoResult.getBrightness();
            this.hue = lightStripDeviceRunningInfoResult.getHue();
            this.saturation = lightStripDeviceRunningInfoResult.getSaturation();
            this.colorTemp = lightStripDeviceRunningInfoResult.getColorTemp();
            if (lightStripDeviceRunningInfoResult.getAutoMode() != null) {
                this.autoMode = lightStripDeviceRunningInfoResult.getAutoMode();
            }
            LightingEffectData lightingEffectData2 = lightStripDeviceRunningInfoResult.getLightingEffectData();
            if (lightingEffectData2 != null) {
                Integer num2 = lightingEffectData2.bAdjusted;
                if (num2 != null && (num = lightingEffectData2.brightness) != null && (lightingEffectData = this.lightingEffectData) != null) {
                    lightingEffectData.brightness = num;
                } else if (num2 == null) {
                    this.lightingEffectData = lightingEffectData2;
                } else {
                    this.lightingEffectData = null;
                }
            } else {
                this.lightingEffectData = null;
            }
            this.musicRhythmEnable = lightStripDeviceRunningInfoResult.isMusicRhythmEnable();
            this.musicRhythmMode = lightStripDeviceRunningInfoResult.getMusicRhythmMode();
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceShadow(Map<String, Object> map) {
        Integer num;
        LightingEffectData lightingEffectData;
        super.updateDeviceShadow(map);
        if (map != null) {
            if (map.containsKey("on")) {
                Object obj = map.get("on");
                this.deviceOn = (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
            }
            if (map.containsKey(DefaultStatesBean.KEY_BRIGHTNESS)) {
                Object obj2 = map.get(DefaultStatesBean.KEY_BRIGHTNESS);
                this.brightness = obj2 instanceof Number ? ((Number) obj2).intValue() : 0;
            }
            if (map.containsKey("hue")) {
                Object obj3 = map.get("hue");
                this.hue = obj3 instanceof Number ? ((Number) obj3).intValue() : 0;
            }
            if (map.containsKey("saturation")) {
                Object obj4 = map.get("saturation");
                this.saturation = obj4 instanceof Number ? ((Number) obj4).intValue() : 0;
            }
            if (map.containsKey("color_temp")) {
                Object obj5 = map.get("color_temp");
                this.colorTemp = obj5 instanceof Number ? ((Number) obj5).intValue() : 0;
            }
            if (map.containsKey(CurrentSmartMode.AUTO_MODE)) {
                Object obj6 = map.get(CurrentSmartMode.AUTO_MODE);
                this.autoEnable = (obj6 instanceof Boolean) && ((Boolean) obj6).booleanValue();
            }
            if (map.containsKey("auto_mode")) {
                this.autoMode = (String) map.get("auto_mode");
            }
            if (map.containsKey("music_rhythm_enable")) {
                Object obj7 = map.get("music_rhythm_enable");
                this.musicRhythmEnable = Boolean.valueOf((obj7 instanceof Boolean) && ((Boolean) obj7).booleanValue());
            }
            if (map.containsKey("music_rhythm_mode")) {
                this.musicRhythmMode = (String) map.get("music_rhythm_mode");
            }
            if (map.containsKey("lighting_effect")) {
                LightingEffectData lightingEffectDataResolveObject = LightingEffectData.resolveObject(map.get("lighting_effect"));
                if (lightingEffectDataResolveObject == null) {
                    this.lightingEffectData = null;
                    return;
                }
                Integer num2 = lightingEffectDataResolveObject.bAdjusted;
                if (num2 != null && (num = lightingEffectDataResolveObject.brightness) != null && (lightingEffectData = this.lightingEffectData) != null) {
                    lightingEffectData.brightness = num;
                } else if (num2 == null) {
                    this.lightingEffectData = lightingEffectDataResolveObject;
                } else {
                    this.lightingEffectData = null;
                }
            }
        }
    }

    public IoTLightStripDevice(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        Integer num;
        LightingEffectData lightingEffectData;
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
        Integer num2 = this.longitude;
        this.hasSetLocationInfo = num2 != null && latitude != null && Math.abs(num2.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
        this.timeDiff = thingSetting.getTimeDiff().intValue();
        this.region = thingSetting.getRegion();
        this.lang = thingSetting.getLang();
        this.specs = thingSetting.getSpecs();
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
                if (thingProperty5.getSpecs() != null) {
                    int min = (int) thingProperty5.getSpecs().getMin();
                    int max = (int) thingProperty5.getSpecs().getMax();
                    if (min != 0 && max != 0 && min <= max) {
                        this.colorTempRange = new int[]{min, max};
                    }
                }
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
            ThingProperty thingProperty8 = thingModel.getThingProperty("music_rhythm_enable");
            if (thingProperty8 != null) {
                Object reportedValue7 = thingShadowResult.getReportedValue(thingProperty8);
                this.musicRhythmEnable = Boolean.valueOf((reportedValue7 instanceof Boolean) && ((Boolean) reportedValue7).booleanValue());
            }
            ThingProperty thingProperty9 = thingModel.getThingProperty("music_rhythm_mode");
            if (thingProperty9 != null) {
                this.musicRhythmMode = (String) thingShadowResult.getReportedValue(thingProperty9);
            }
            if (thingModel.getThingProperty("lighting_effect") != null) {
                LightingEffectData lightingEffectDataResolveObject = LightingEffectData.resolveObject((thingShadowResult.getState() == null || thingShadowResult.getState().getReported() == null) ? null : thingShadowResult.getState().getReported().get("lighting_effect"));
                if (lightingEffectDataResolveObject == null) {
                    this.lightingEffectData = null;
                    return;
                }
                Integer num3 = lightingEffectDataResolveObject.bAdjusted;
                if (num3 != null && (num = lightingEffectDataResolveObject.brightness) != null && (lightingEffectData = this.lightingEffectData) != null) {
                    lightingEffectData.brightness = num;
                } else if (num3 == null) {
                    this.lightingEffectData = lightingEffectDataResolveObject;
                } else {
                    this.lightingEffectData = null;
                }
            }
        }
    }
}
