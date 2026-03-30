package com.tplinkra.router.iotrouter.rules.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteRuleRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73507id;

    public Long getId() {
        return this.f73507id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.deleteRule;
    }

    public void setId(Long l11) {
        this.f73507id = l11;
    }
}
