package com.tplinkra.iot.common.utils;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class HealthCheckRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "healthCheck";
    }
}
