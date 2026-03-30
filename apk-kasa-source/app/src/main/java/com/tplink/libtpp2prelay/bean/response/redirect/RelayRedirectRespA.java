package com.tplink.libtpp2prelay.bean.response.redirect;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class RelayRedirectRespA {

    /* JADX INFO: renamed from: ip, reason: collision with root package name */
    @c("ip")
    private String f71151ip;

    @c("relay")
    private String relay;

    @c("relays")
    private String relays;

    @c("url")
    private String url;

    public String getIp() {
        return this.f71151ip;
    }

    public String getRelay() {
        return this.relay;
    }

    public String getRelays() {
        return this.relays;
    }

    public String getUrl() {
        return this.url;
    }

    public void setIp(String ip2) {
        this.f71151ip = ip2;
    }

    public void setRelay(String relay) {
        this.relay = relay;
    }

    public void setRelays(String relays) {
        this.relays = relays;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
