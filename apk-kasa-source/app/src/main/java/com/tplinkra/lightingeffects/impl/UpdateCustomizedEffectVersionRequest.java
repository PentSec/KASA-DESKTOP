package com.tplinkra.lightingeffects.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.lightingeffects.AbstractLightingEffects;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateCustomizedEffectVersionRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73293id;
    private Integer version;

    public String getId() {
        return this.f73293id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractLightingEffects.updateCustomizedEffectVersion;
    }

    public Integer getVersion() {
        return this.version;
    }

    public void setId(String str) {
        this.f73293id = str;
    }

    public void setVersion(Integer num) {
        this.version = num;
    }
}
