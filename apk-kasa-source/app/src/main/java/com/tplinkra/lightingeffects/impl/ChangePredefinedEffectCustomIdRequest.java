package com.tplinkra.lightingeffects.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.lightingeffects.AbstractLightingEffects;

/* JADX INFO: loaded from: classes7.dex */
public class ChangePredefinedEffectCustomIdRequest extends Request {
    private String customId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73286id;

    public String getCustomId() {
        return this.customId;
    }

    public String getId() {
        return this.f73286id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractLightingEffects.changePredefinedEffectCustomId;
    }

    public void setCustomId(String str) {
        this.customId = str;
    }

    public void setId(String str) {
        this.f73286id = str;
    }
}
