package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.networks.ExternalNetwork;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveLinkedAccountRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72716id;
    private ExternalNetwork network;

    public Long getId() {
        return this.f72716id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.retrieveLinkedAccount;
    }

    public ExternalNetwork getNetwork() {
        return this.network;
    }

    public void setId(Long l11) {
        this.f72716id = l11;
    }

    public void setNetwork(ExternalNetwork externalNetwork) {
        this.network = externalNetwork;
    }
}
