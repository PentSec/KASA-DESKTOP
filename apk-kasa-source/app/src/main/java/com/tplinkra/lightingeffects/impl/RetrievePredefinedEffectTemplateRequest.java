package com.tplinkra.lightingeffects.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.lightingeffects.AbstractLightingEffects;

/* JADX INFO: loaded from: classes7.dex */
public class RetrievePredefinedEffectTemplateRequest extends Request {
    private String predefinedEffectId;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractLightingEffects.retrievePredefinedEffectTemplate;
    }

    public String getPredefinedEffectId() {
        return this.predefinedEffectId;
    }

    public void setPredefinedEffectId(String str) {
        this.predefinedEffectId = str;
    }
}
