package com.tplinkra.lightingeffects.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.lightingeffects.AbstractLightingEffects;
import com.tplinkra.lightingeffects.model.PredefinedEffect;

/* JADX INFO: loaded from: classes7.dex */
public class CreatePredefinedEffectRequest extends Request {
    private PredefinedEffect effect;

    public PredefinedEffect getEffect() {
        return this.effect;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractLightingEffects.createPredefinedEffect;
    }

    public void setEffect(PredefinedEffect predefinedEffect) {
        this.effect = predefinedEffect;
    }
}
