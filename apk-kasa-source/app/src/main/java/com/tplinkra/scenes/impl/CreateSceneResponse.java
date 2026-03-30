package com.tplinkra.scenes.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class CreateSceneResponse extends Response {
    private IOTScene scene;

    public IOTScene getScene() {
        return this.scene;
    }

    public void setScene(IOTScene iOTScene) {
        this.scene = iOTScene;
    }
}
