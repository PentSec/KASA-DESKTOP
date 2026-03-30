package com.tplinkra.lightingeffects.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.lightingeffects.AbstractLightingEffects;
import com.tplinkra.lightingeffects.model.PredefinedEffectTemplate;

/* JADX INFO: loaded from: classes7.dex */
public class CreatePredefinedEffectTemplateRequest extends Request {
    private PredefinedEffectTemplate predefinedEffectTemplate;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractLightingEffects.createPredefinedEffectTemplate;
    }

    public PredefinedEffectTemplate getPredefinedEffectTemplate() {
        return this.predefinedEffectTemplate;
    }

    public void setPredefinedEffectTemplate(PredefinedEffectTemplate predefinedEffectTemplate) {
        this.predefinedEffectTemplate = predefinedEffectTemplate;
    }
}
