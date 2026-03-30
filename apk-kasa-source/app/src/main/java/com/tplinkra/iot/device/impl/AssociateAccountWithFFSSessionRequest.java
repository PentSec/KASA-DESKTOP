package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.device.AbstractDevice;
import com.tplinkra.iot.device.model.FFSSession;

/* JADX INFO: loaded from: classes7.dex */
public class AssociateAccountWithFFSSessionRequest extends Request {
    private FFSSession ffsSession;

    public FFSSession getFfsSession() {
        return this.ffsSession;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.associateAccountWithFFSSession;
    }

    public void setFfsSession(FFSSession fFSSession) {
        this.ffsSession = fFSSession;
    }
}
