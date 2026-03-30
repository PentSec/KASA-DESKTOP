package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.context.UserContextImpl;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateTerminalRequest extends Request {
    private UserContextImpl terminal;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.updateTerminal;
    }

    public UserContextImpl getTerminal() {
        return this.terminal;
    }

    public void setTerminal(UserContextImpl userContextImpl) {
        this.terminal = userContextImpl;
    }
}
