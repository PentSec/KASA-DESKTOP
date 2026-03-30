package com.tplink.libtpnetwork.IoTNetwork.bean.group;

import androidx.annotation.Nullable;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;

/* JADX INFO: loaded from: classes6.dex */
public class GroupLightingEffectBean {
    private DeviceLightingEffect mKasaDeviceLightingEffect;
    private LightingEffectData mLightingEffectData;

    public GroupLightingEffectBean(LightingEffectData lightingEffectData, DeviceLightingEffect deviceLightingEffect) {
        this.mLightingEffectData = lightingEffectData;
        this.mKasaDeviceLightingEffect = deviceLightingEffect;
    }

    @Nullable
    public DeviceLightingEffect getKasaDeviceLightingEffect() {
        return this.mKasaDeviceLightingEffect;
    }

    @Nullable
    public LightingEffectData getLightingEffectData() {
        return this.mLightingEffectData;
    }

    public void setKasaDeviceLightingEffect(DeviceLightingEffect deviceLightingEffect) {
        this.mKasaDeviceLightingEffect = deviceLightingEffect;
    }

    public void setLightingEffectData(LightingEffectData lightingEffectData) {
        this.mLightingEffectData = lightingEffectData;
    }
}
