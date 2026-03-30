package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.networks.ExternalNetwork;

/* JADX INFO: loaded from: classes7.dex */
public class GetUserRequest extends Request {
    private String dcid;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72713id;
    private ExternalNetwork network;

    public String getDcid() {
        return this.dcid;
    }

    public Long getId() {
        return this.f72713id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.getUser;
    }

    public ExternalNetwork getNetwork() {
        return this.network;
    }

    public void setDcid(String str) {
        this.dcid = str;
    }

    public void setId(Long l11) {
        this.f72713id = l11;
    }

    public void setNetwork(ExternalNetwork externalNetwork) {
        this.network = externalNetwork;
    }
}
