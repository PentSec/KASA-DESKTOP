package com.tplink.libtapoiotnetwork.bean.colorbulb;

import androidx.annotation.Nullable;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import java.io.Serializable;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class LightStateBean implements Serializable {
    private Integer brightness;

    @c("color_temp")
    private Integer colorTemp;
    private Integer hue;

    @c("lighting_effect")
    private LightingEffectData lightingEffectData;

    /* JADX INFO: renamed from: on, reason: collision with root package name */
    private Boolean f67953on;
    private Integer saturation;

    public LightStateBean() {
    }

    public int getBrightness() {
        Integer num = this.brightness;
        if (num == null) {
            return 100;
        }
        return num.intValue();
    }

    public int getColorTemp() {
        Integer num = this.colorTemp;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int getHue() {
        Integer num = this.hue;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Nullable
    public LightingEffectData getLightingEffectData() {
        return this.lightingEffectData;
    }

    public int getSaturation() {
        Integer num = this.saturation;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public boolean isOn() {
        Boolean bool = this.f67953on;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public void setBrightness(int i11) {
        this.brightness = Integer.valueOf(i11);
    }

    public void setColorTemp(int i11) {
        this.colorTemp = Integer.valueOf(i11);
    }

    public void setHue(int i11) {
        this.hue = Integer.valueOf(i11);
    }

    public void setLightingEffectData(LightingEffectData lightingEffectData) {
        this.lightingEffectData = lightingEffectData;
    }

    public void setOn(boolean z11) {
        this.f67953on = Boolean.valueOf(z11);
    }

    public void setSaturation(int i11) {
        this.saturation = Integer.valueOf(i11);
    }

    public LightStateBean(boolean z11) {
        if (z11) {
            this.hue = 0;
            this.saturation = 0;
            this.colorTemp = 0;
            this.brightness = 0;
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public LightStateBean m100clone() {
        return new LightStateBean(getHue(), getSaturation(), getColorTemp(), getBrightness());
    }

    public LightStateBean(int i11, int i12, int i13, int i14) {
        this.hue = Integer.valueOf(i11);
        this.saturation = Integer.valueOf(i12);
        this.colorTemp = Integer.valueOf(i13);
        this.brightness = Integer.valueOf(i14);
    }

    public LightStateBean(List<Integer> list) {
        if (list == null || list.size() != 4) {
            return;
        }
        this.brightness = list.get(0);
        this.hue = list.get(1);
        this.saturation = list.get(2);
        this.colorTemp = list.get(3);
    }

    public LightStateBean(@Nullable LightStateBean lightStateBean) {
        if (lightStateBean != null) {
            this.hue = lightStateBean.hue;
            this.saturation = lightStateBean.saturation;
            this.brightness = lightStateBean.brightness;
            this.colorTemp = lightStateBean.colorTemp;
            this.f67953on = lightStateBean.f67953on;
            this.lightingEffectData = lightStateBean.lightingEffectData;
        }
    }
}
