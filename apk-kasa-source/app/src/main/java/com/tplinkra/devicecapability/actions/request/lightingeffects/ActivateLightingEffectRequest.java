package com.tplinkra.devicecapability.actions.request.lightingeffects;

import com.tplinkra.devicecapability.actions.request.ActionRequest;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;

/* JADX INFO: loaded from: classes7.dex */
public class ActivateLightingEffectRequest extends ActionRequest {
    private DeviceLightingEffect deviceLightingEffect;

    public static final class Builder {
        private DeviceLightingEffect deviceLightingEffect;

        public ActivateLightingEffectRequest build() {
            ActivateLightingEffectRequest activateLightingEffectRequest = new ActivateLightingEffectRequest();
            activateLightingEffectRequest.setDeviceLightingEffect(this.deviceLightingEffect);
            return activateLightingEffectRequest;
        }

        public Builder schedule(DeviceLightingEffect deviceLightingEffect) {
            this.deviceLightingEffect = deviceLightingEffect;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public DeviceLightingEffect getDeviceLightingEffect() {
        return this.deviceLightingEffect;
    }

    public void setDeviceLightingEffect(DeviceLightingEffect deviceLightingEffect) {
        this.deviceLightingEffect = deviceLightingEffect;
    }
}
