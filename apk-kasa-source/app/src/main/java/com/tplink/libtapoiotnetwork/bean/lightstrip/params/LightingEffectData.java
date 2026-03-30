package com.tplink.libtapoiotnetwork.bean.lightstrip.params;

import androidx.annotation.Nullable;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;
import qb0.a;
import xc0.b;

/* JADX INFO: loaded from: classes6.dex */
public class LightingEffectData implements Serializable {
    public Integer bAdjusted;
    public Integer[][] backgrounds;
    public Integer brightness;
    public Integer[] brightness_range;
    public Integer custom;
    public Integer direction;
    public Integer[][] display_colors;
    public Integer duration;
    public Integer enable;
    public Integer expansion_strategy;
    public Integer fadeoff;
    public Integer[] hue_range;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public String f67957id;
    public Integer[][] init_states;
    public String name;
    public Integer random_seed;
    public Integer repeat_times;
    public Integer[] saturation_range;
    public Integer segment_length;
    public Integer[] segments;
    public Integer[][] sequence;
    public Integer spread;
    public Integer transition;
    public Integer[] transition_range;
    public String type;

    @Nullable
    public static LightingEffectData resolveObject(@Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return (LightingEffectData) b.b(b.g(obj), LightingEffectData.class);
        } catch (Exception e11) {
            a.q("LightStrip", "lightingEffect to Json Error: " + e11);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LightingEffectData lightingEffectData = (LightingEffectData) obj;
        boolean z11 = Objects.equals(this.f67957id, lightingEffectData.f67957id) && Objects.equals(this.type, lightingEffectData.type) && Objects.equals(this.name, lightingEffectData.name) && Objects.equals(this.custom, lightingEffectData.custom) && Objects.equals(this.brightness, lightingEffectData.brightness);
        return "static".equals(this.type) ? z11 && Arrays.deepEquals(this.sequence, lightingEffectData.sequence) : z11 && Arrays.deepEquals(this.display_colors, lightingEffectData.display_colors);
    }

    public int hashCode() {
        return (Objects.hash(this.f67957id, this.type, this.name, this.custom, this.brightness) * 31) + Arrays.hashCode(this.display_colors);
    }

    public boolean isGoogleLightingEffect() {
        String str = this.f67957id;
        if (str != null) {
            return str.startsWith("Google_Lighting_Effects");
        }
        return false;
    }
}
