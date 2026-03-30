package com.tplinkra.router.iotrouter.scenes.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.scenes.AbstractScene;

/* JADX INFO: loaded from: classes7.dex */
public class ListScenesRequest extends Request {
    private Long accountId;

    public Long getAccountId() {
        return this.accountId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractScene.listScenes;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }
}
