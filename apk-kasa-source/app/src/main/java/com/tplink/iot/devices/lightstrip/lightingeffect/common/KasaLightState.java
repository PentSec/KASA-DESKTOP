package com.tplink.iot.devices.lightstrip.lightingeffect.common;

import java.io.Serializable;
import v00.RGB;

/* JADX INFO: loaded from: classes4.dex */
public class KasaLightState implements Serializable {
    private static final long serialVersionUID = 1;
    private Integer brightness;
    private Integer colorTemperature;
    private Integer endIndex;
    private String hex;
    private Integer hue;
    private Integer index;
    private LightingEffectStateMeta lightingEffectState;
    private KasaLightMode mode;
    private Integer relayState;
    private RGB rgb;
    private Integer saturation;
    private Integer startIndex;
    private Integer transitionPeriod;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private KasaLightMode f40187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f40188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f40189c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f40190d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f40191e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Integer f40192f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f40193g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f40194h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Integer f40195i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Integer f40196j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f40197k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private RGB f40198l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private LightingEffectStateMeta f40199m;

        public b n(Integer num) {
            this.f40192f = num;
            return this;
        }

        public KasaLightState o() {
            return new KasaLightState(this);
        }

        public b p(Integer num) {
            this.f40196j = num;
            return this;
        }

        public b q(Integer num) {
            this.f40189c = num;
            return this;
        }

        public b r(Integer num) {
            this.f40188b = num;
            return this;
        }

        public b s(Integer num) {
            this.f40190d = num;
            return this;
        }

        public b t(Integer num) {
            this.f40195i = num;
            return this;
        }

        private b() {
        }
    }

    public static b builder() {
        return new b();
    }

    public Integer getBrightness() {
        return this.brightness;
    }

    public Integer getColorTemperature() {
        return this.colorTemperature;
    }

    public Integer getEndIndex() {
        return this.endIndex;
    }

    public String getHex() {
        return this.hex;
    }

    public Integer getHue() {
        return this.hue;
    }

    public Integer getIndex() {
        return this.index;
    }

    public LightingEffectStateMeta getLightingEffectState() {
        return this.lightingEffectState;
    }

    public KasaLightMode getMode() {
        return this.mode;
    }

    public Integer getRelayState() {
        return this.relayState;
    }

    public RGB getRgb() {
        return this.rgb;
    }

    public Integer getSaturation() {
        return this.saturation;
    }

    public Integer getStartIndex() {
        return this.startIndex;
    }

    public Integer getTransitionPeriod() {
        return this.transitionPeriod;
    }

    public void merge(KasaLightState kasaLightState) {
        if (kasaLightState.getMode() != null) {
            setMode(kasaLightState.getMode());
        }
        if (kasaLightState.getRelayState() != null) {
            setRelayState(kasaLightState.getRelayState());
        }
        if (kasaLightState.getBrightness() != null) {
            setBrightness(kasaLightState.getBrightness());
        }
        if (kasaLightState.getHex() != null) {
            setHex(kasaLightState.getHex());
        }
        if (kasaLightState.getHue() != null) {
            setHue(kasaLightState.getHue());
        }
        if (kasaLightState.getSaturation() != null) {
            setSaturation(kasaLightState.getSaturation());
        }
        if (kasaLightState.getColorTemperature() != null) {
            setColorTemperature(kasaLightState.getColorTemperature());
        }
        if (kasaLightState.getLightingEffectState() != null) {
            LightingEffectStateMeta lightingEffectState = getLightingEffectState();
            if (lightingEffectState == null) {
                lightingEffectState = new LightingEffectStateMeta();
            }
            lightingEffectState.merge(kasaLightState.getLightingEffectState());
            setLightingEffectState(lightingEffectState);
        }
    }

    public void setBrightness(Integer num) {
        this.brightness = num;
    }

    public void setColorTemperature(Integer num) {
        this.colorTemperature = num;
    }

    public void setEndIndex(Integer num) {
        this.endIndex = num;
    }

    public void setHex(String str) {
        this.hex = str;
    }

    public void setHue(Integer num) {
        this.hue = num;
    }

    public void setIndex(Integer num) {
        this.index = num;
    }

    public void setLightingEffectState(LightingEffectStateMeta lightingEffectStateMeta) {
        this.lightingEffectState = lightingEffectStateMeta;
    }

    public void setMode(KasaLightMode kasaLightMode) {
        this.mode = kasaLightMode;
    }

    public void setRelayState(Integer num) {
        this.relayState = num;
    }

    public void setRgb(RGB rgb) {
        this.rgb = rgb;
    }

    public void setSaturation(Integer num) {
        this.saturation = num;
    }

    public void setStartIndex(Integer num) {
        this.startIndex = num;
    }

    public void setTransitionPeriod(Integer num) {
        this.transitionPeriod = num;
    }

    public String toString() {
        return "LightState{mode=" + this.mode + ", relayState=" + this.relayState + ", hue=" + this.hue + ", saturation=" + this.saturation + ", colorTemperature=" + this.colorTemperature + ", brightness=" + this.brightness + ", index=" + this.index + ", startIndex=" + this.startIndex + ", endIndex=" + this.endIndex + ", lightingEffectState=" + this.lightingEffectState + '}';
    }

    public KasaLightState() {
    }

    private KasaLightState(b bVar) {
        setMode(bVar.f40187a);
        setRelayState(bVar.f40188b);
        setHue(bVar.f40189c);
        setSaturation(bVar.f40190d);
        setColorTemperature(bVar.f40191e);
        setBrightness(bVar.f40192f);
        setTransitionPeriod(bVar.f40193g);
        setIndex(bVar.f40194h);
        setStartIndex(bVar.f40195i);
        setEndIndex(bVar.f40196j);
        setHex(bVar.f40197k);
        setRgb(bVar.f40198l);
        setLightingEffectState(bVar.f40199m);
    }
}
