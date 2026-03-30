package com.tplink.libtpnetwork.IoTNetwork.bean.bulb;

import android.text.TextUtils;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DesiredStatesBean implements Serializable {
    private boolean auto;

    @c("auto_mode")
    private String autoMode;
    private int brightness;

    @c("color_temp")
    private int colorTemp;

    @c("fan_sleep_mode_on")
    private boolean fanSleepModeOn;

    @c("fan_speed_level")
    private int fanSpeedLevel;

    @c("frost_protection_on")
    private boolean frostProtectionOn;
    private int hue;

    @c("lighting_effect")
    private LightingEffectData lightingEffectData;

    /* JADX INFO: renamed from: on, reason: collision with root package name */
    private boolean f70243on;
    private int saturation;

    @c("target_temp")
    private int targetTemp;

    @c("temp_unit")
    private String tempUnit;
    public transient boolean isTRV = false;
    public transient boolean isFan = false;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DesiredStatesBean)) {
            return false;
        }
        DesiredStatesBean desiredStatesBean = (DesiredStatesBean) obj;
        if (this.isFan) {
            boolean z11 = this.fanSleepModeOn;
            if (z11 == desiredStatesBean.fanSleepModeOn) {
                if (z11) {
                    return true;
                }
                int i11 = this.fanSpeedLevel;
                if (i11 == desiredStatesBean.fanSpeedLevel) {
                    return i11 != 0 || this.f70243on == desiredStatesBean.f70243on;
                }
            }
        } else if (this.isTRV) {
            boolean z12 = this.frostProtectionOn;
            if (z12 == desiredStatesBean.frostProtectionOn) {
                if (z12) {
                    return true;
                }
                return this.targetTemp == desiredStatesBean.targetTemp && TextUtils.equals(this.tempUnit, desiredStatesBean.tempUnit);
            }
        } else if (this.f70243on == desiredStatesBean.f70243on && this.auto == desiredStatesBean.isAuto()) {
            boolean z13 = this.f70243on;
            if (z13 && this.auto) {
                return TextUtils.equals(this.autoMode, desiredStatesBean.getAutoMode());
            }
            LightingEffectData lightingEffectData = this.lightingEffectData;
            if (lightingEffectData != null) {
                return Objects.equals(lightingEffectData, desiredStatesBean.lightingEffectData);
            }
            if (z13) {
                return this.brightness == desiredStatesBean.brightness && this.colorTemp == desiredStatesBean.getColorTemp() && this.hue == desiredStatesBean.getHue() && this.saturation == desiredStatesBean.saturation;
            }
            return true;
        }
        return false;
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

    public int getFanSpeedLevel() {
        return this.fanSpeedLevel;
    }

    public int getHue() {
        return this.hue;
    }

    public LightingEffectData getLightingEffectData() {
        return this.lightingEffectData;
    }

    public int getSaturation() {
        return this.saturation;
    }

    public int getTargetTemp() {
        return this.targetTemp;
    }

    public String getTempUnit() {
        return this.tempUnit;
    }

    public int hashCode() {
        return this.brightness * (this.f70243on ? 1231 : 1237);
    }

    public boolean isAuto() {
        return this.auto;
    }

    public boolean isFanSleepModeOn() {
        return this.fanSleepModeOn;
    }

    public boolean isFrostProtectionOn() {
        return this.frostProtectionOn;
    }

    public boolean isOn() {
        return this.f70243on;
    }

    public void setAuto(boolean z11) {
        this.auto = z11;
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

    public void setFanSleepModeOn(boolean z11) {
        this.fanSleepModeOn = z11;
    }

    public void setFanSpeedLevel(int i11) {
        this.fanSpeedLevel = i11;
    }

    public void setFrostProtectionOn(boolean z11) {
        this.frostProtectionOn = z11;
    }

    public void setHue(int i11) {
        this.hue = i11;
    }

    public void setLightingEffectData(LightingEffectData lightingEffectData) {
        this.lightingEffectData = lightingEffectData;
    }

    public void setOn(boolean z11) {
        this.f70243on = z11;
    }

    public void setSaturation(int i11) {
        this.saturation = i11;
    }

    public void setTargetTemp(int i11) {
        this.targetTemp = i11;
    }

    public void setTempUnit(String str) {
        this.tempUnit = str;
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        if (this.isFan) {
            map.put("on", Boolean.valueOf(this.f70243on));
            boolean z11 = this.fanSleepModeOn;
            if (z11) {
                map.put("fan_sleep_mode_on", Boolean.valueOf(z11));
            } else {
                int i11 = this.fanSpeedLevel;
                if (i11 > 0) {
                    map.put("fan_speed_level", Integer.valueOf(i11));
                }
            }
        } else if (this.isTRV) {
            map.put("frost_protection_on", Boolean.valueOf(this.frostProtectionOn));
            if (!this.frostProtectionOn) {
                map.put("target_temp", Integer.valueOf(this.targetTemp));
                map.put("temp_unit", this.tempUnit);
            }
        } else {
            map.put("on", Boolean.valueOf(this.f70243on));
            if (this.f70243on) {
                LightingEffectData lightingEffectData = this.lightingEffectData;
                if (lightingEffectData != null) {
                    map.put("lighting_effect", b.j(lightingEffectData));
                } else {
                    boolean z12 = this.auto;
                    if (z12) {
                        map.put(CurrentSmartMode.AUTO_MODE, Boolean.valueOf(z12));
                        String str = this.autoMode;
                        if (str != null) {
                            map.put("auto_mode", str);
                        }
                    } else {
                        map.put(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(this.brightness));
                        map.put("color_temp", Integer.valueOf(this.colorTemp));
                        map.put("saturation", Integer.valueOf(this.saturation));
                        map.put("hue", Integer.valueOf(this.hue));
                    }
                }
            }
        }
        return map;
    }
}
