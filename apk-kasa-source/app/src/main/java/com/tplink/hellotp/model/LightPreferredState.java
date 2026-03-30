package com.tplink.hellotp.model;

import android.content.Context;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;
import java.util.Comparator;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class LightPreferredState implements Serializable, Comparable<LightPreferredState> {
    public int brightness;
    public int colorTemp;
    public int hue;
    public int index;
    public int saturation;

    public static class LightStateComparator implements Comparator<LightPreferredState> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(LightPreferredState lightPreferredState, LightPreferredState lightPreferredState2) {
            if (lightPreferredState == null || lightPreferredState2 == null) {
                return -1;
            }
            return Integer.compare(lightPreferredState.index, lightPreferredState2.index);
        }
    }

    public LightPreferredState() {
    }

    @JsonIgnore
    public void clonePreset(LightPreferredState lightPreferredState) {
        this.index = lightPreferredState.index;
        this.hue = lightPreferredState.hue;
        this.saturation = lightPreferredState.saturation;
        this.brightness = lightPreferredState.brightness;
        this.colorTemp = lightPreferredState.colorTemp;
    }

    public int getBrightness() {
        return this.brightness;
    }

    public int getColorTemp() {
        return this.colorTemp;
    }

    @JsonIgnore
    public String getDisplayName(Context context) {
        return SmartBulb.HSBTToName(context, this.hue, this.saturation, this.brightness, this.colorTemp);
    }

    public int getHue() {
        return this.hue;
    }

    public int getIndex() {
        return this.index;
    }

    @JsonIgnore
    public String getIndexName(Context context) {
        return context.getString(p.bulb_preset, Integer.valueOf(this.index + 1));
    }

    public int getSaturation() {
        return this.saturation;
    }

    @JsonIgnore
    public boolean isEqualToDefaultBehavior(LightState lightState) {
        return this.index == lightState.getIndex();
    }

    public LightPreferredState(int i11, int i12, int i13, int i14, int i15) {
        this.index = i11;
        this.hue = i12;
        this.saturation = i13;
        this.brightness = i14;
        this.colorTemp = i15;
    }

    @Override // java.lang.Comparable
    public int compareTo(LightPreferredState lightPreferredState) {
        if (lightPreferredState == null) {
            return -1;
        }
        return this.index - lightPreferredState.index;
    }
}
