package com.tplinkra.scenes.impl;

import com.tplinkra.iot.common.index.ReindexRequest;
import com.tplinkra.scenes.AbstractScene;

/* JADX INFO: loaded from: classes7.dex */
public class ReindexScenesRequest extends ReindexRequest {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractScene.reindexScenes;
    }
}
