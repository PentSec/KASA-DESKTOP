package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class PingRequest extends Request {
    public static final String METHOD = "ping";

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return METHOD;
    }
}
