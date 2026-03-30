package com.tplinkra.scenes.impl;

import com.tplinkra.scenes.AbstractScene;

/* JADX INFO: loaded from: classes7.dex */
public class EditSceneRequest extends CreateSceneRequest {
    @Override // com.tplinkra.scenes.impl.CreateSceneRequest, com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractScene.editScene;
    }
}
