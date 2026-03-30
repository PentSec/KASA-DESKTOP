package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceIconResponse extends Response {
    private String hash;
    private String icon;

    public String getHash() {
        return this.hash;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setHash(String str) {
        this.hash = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }
}
