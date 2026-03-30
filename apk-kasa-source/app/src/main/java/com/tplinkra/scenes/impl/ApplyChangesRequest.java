package com.tplinkra.scenes.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class ApplyChangesRequest extends Request {
    private String sceneId;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "applyChanges";
    }

    public String getSceneId() {
        return this.sceneId;
    }

    public void setSceneId(String str) {
        this.sceneId = str;
    }
}
