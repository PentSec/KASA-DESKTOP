package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class ReplaceTerminalRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72714id;
    private String previousId;

    public String getId() {
        return this.f72714id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.replaceTerminal;
    }

    public String getPreviousId() {
        return this.previousId;
    }

    public void setId(String str) {
        this.f72714id = str;
    }

    public void setPreviousId(String str) {
        this.previousId = str;
    }
}
