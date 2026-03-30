package com.tplinkra.scenes.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.scenes.AbstractScene;

/* JADX INFO: loaded from: classes7.dex */
public class ScenePlayedRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73515id;

    public Long getId() {
        return this.f73515id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractScene.scenePlayed;
    }

    public void setId(Long l11) {
        this.f73515id = l11;
    }
}
