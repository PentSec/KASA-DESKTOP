package com.tplinkra.lightingeffects.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.lightingeffects.model.PredefinedEffect;

/* JADX INFO: loaded from: classes7.dex */
public class ChangePredefinedEffectCustomIdResponse extends Response {
    private PredefinedEffect effect;

    public PredefinedEffect getEffect() {
        return this.effect;
    }

    public void setEffect(PredefinedEffect predefinedEffect) {
        this.effect = predefinedEffect;
    }
}
