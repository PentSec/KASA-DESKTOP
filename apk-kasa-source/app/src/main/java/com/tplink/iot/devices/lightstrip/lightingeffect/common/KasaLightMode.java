package com.tplink.iot.devices.lightstrip.lightingeffect.common;

import com.tplink.hellotp.model.LightState;

/* JADX INFO: loaded from: classes4.dex */
public enum KasaLightMode {
    NORMAL("normal"),
    CIRCADIAN("circadian"),
    LAST_STATUS(LightState.MODE_LAST_STATUS),
    INSTANT_ON_OFF("instant_on_off"),
    GENTLE_ON_OFF("gentle_on_off"),
    NONE("none"),
    LIGHTING_EFFECT("lighting_effect"),
    CUSTOMIZE_PRESET(LightState.MODE_CUSTOMIZE_PRESET);

    private String value;

    KasaLightMode(String str) {
        this.value = str;
    }

    public static KasaLightMode fromValue(String str) {
        for (KasaLightMode kasaLightMode : values()) {
            if (kasaLightMode.getValue().equalsIgnoreCase(str)) {
                return kasaLightMode;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
