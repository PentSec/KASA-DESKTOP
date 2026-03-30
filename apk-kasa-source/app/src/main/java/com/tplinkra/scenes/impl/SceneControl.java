package com.tplinkra.scenes.impl;

import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class SceneControl extends IOTRequest {
    private String controlId;

    public SceneControl() {
    }

    @Deprecated
    public String getControlId() {
        return getRequestId();
    }

    @Deprecated
    public void setControlId(String str) {
        setRequestId(str);
    }

    public SceneControl(IOTContext iOTContext, Request request) {
        super(iOTContext, request);
    }
}
