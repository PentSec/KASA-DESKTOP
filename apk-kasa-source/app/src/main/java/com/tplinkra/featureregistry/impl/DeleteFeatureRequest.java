package com.tplinkra.featureregistry.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteFeatureRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72684id;

    public Long getId() {
        return this.f72684id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteFeature";
    }

    public void setId(Long l11) {
        this.f72684id = l11;
    }
}
