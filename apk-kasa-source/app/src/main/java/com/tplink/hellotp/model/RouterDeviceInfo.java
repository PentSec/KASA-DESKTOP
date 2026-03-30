package com.tplink.hellotp.model;

import x7.j;

/* JADX INFO: loaded from: classes3.dex */
public class RouterDeviceInfo extends j {
    public RouterDeviceInfo() {
        this.f92558a = new String[]{"com.tplink.routercontrol.router_model", "com.tplink.routercontrol.router_firmware", "com.tplink.routercontrol.router_last_login"};
        this.f92559b = new String[3];
    }

    public String getFirmwareVersion() {
        return this.f92559b[1];
    }

    public String getLastLogin() {
        return this.f92559b[2];
    }

    public String getModel() {
        return this.f92559b[0];
    }

    public void setFirmwareVersion(String str) {
        this.f92559b[1] = str;
    }

    public void setLastLogin(String str) {
        this.f92559b[2] = str;
    }

    public void setModel(String str) {
        this.f92559b[0] = str;
    }
}
