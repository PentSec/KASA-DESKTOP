package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.networks.ExternalNetwork;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveLinkedTerminalRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72717id;
    private ExternalNetwork network;
    private String terminalId;

    public Long getId() {
        return this.f72717id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.retrieveLinkedTerminal;
    }

    public ExternalNetwork getNetwork() {
        return this.network;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public void setId(Long l11) {
        this.f72717id = l11;
    }

    public void setNetwork(ExternalNetwork externalNetwork) {
        this.network = externalNetwork;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }
}
