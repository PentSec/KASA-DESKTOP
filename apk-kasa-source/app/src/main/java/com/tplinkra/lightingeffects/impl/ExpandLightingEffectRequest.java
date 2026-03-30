package com.tplinkra.lightingeffects.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.lightingeffects.AbstractLightingEffects;

/* JADX INFO: loaded from: classes7.dex */
public class ExpandLightingEffectRequest extends Request {
    public static final String CUSTOMIZED = "customized";
    public static final String PREDEFINED = "predefined";
    private String customId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73290id;
    private Integer length;
    private String type;

    public String getCustomId() {
        return this.customId;
    }

    public String getId() {
        return this.f73290id;
    }

    public Integer getLength() {
        return this.length;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractLightingEffects.expandLightingEffect;
    }

    public String getType() {
        return this.type;
    }

    public void setCustomId(String str) {
        this.customId = str;
    }

    public void setId(String str) {
        this.f73290id = str;
    }

    public void setLength(Integer num) {
        this.length = num;
    }

    public void setType(String str) {
        this.type = str;
    }
}
