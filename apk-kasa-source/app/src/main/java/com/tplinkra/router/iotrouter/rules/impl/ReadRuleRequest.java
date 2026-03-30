package com.tplinkra.router.iotrouter.rules.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class ReadRuleRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73508id;

    public Long getId() {
        return this.f73508id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "readRule";
    }

    public void setId(Long l11) {
        this.f73508id = l11;
    }
}
