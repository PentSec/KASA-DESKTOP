package com.tplinkra.lightingeffects.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.lightingeffects.AbstractLightingEffects;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteCustomizedEffectRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73288id;

    public String getId() {
        return this.f73288id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractLightingEffects.deleteCustomizedEffect;
    }

    public void setId(String str) {
        this.f73288id = str;
    }
}
