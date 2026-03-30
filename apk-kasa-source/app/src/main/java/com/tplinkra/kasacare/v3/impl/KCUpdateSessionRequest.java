package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.kasacare.v3.model.KCSession;

/* JADX INFO: loaded from: classes7.dex */
public class KCUpdateSessionRequest extends Request {
    private KCSession session;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateSession";
    }

    public KCSession getSession() {
        return this.session;
    }

    public void setSession(KCSession kCSession) {
        this.session = kCSession;
    }
}
