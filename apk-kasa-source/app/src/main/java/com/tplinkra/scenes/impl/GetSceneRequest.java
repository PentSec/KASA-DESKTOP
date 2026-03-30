package com.tplinkra.scenes.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.scenes.AbstractScene;

/* JADX INFO: loaded from: classes7.dex */
public class GetSceneRequest extends Request {

    @Deprecated
    private String _id;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73511id;

    @Deprecated
    public String _id() {
        return this._id;
    }

    public Long getId() {
        return this.f73511id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractScene.getScene;
    }

    public void setId(Long l11) {
        this.f73511id = l11;
    }

    @Deprecated
    public void _id(String str) {
        this._id = str;
    }
}
