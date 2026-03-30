package com.tplink.libtapoiotnetwork.bean.common.params;

import com.tplink.libutility.Base64TypeAdapter;
import z3.b;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceAccountBean {

    @b(Base64TypeAdapter.class)
    private String password;

    @b(Base64TypeAdapter.class)
    private String username;

    public DeviceAccountBean() {
    }

    public String getPassword() {
        return this.password;
    }

    public String getUsername() {
        return this.username;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public DeviceAccountBean(String str, String str2) {
        this.username = str;
        this.password = str2;
    }
}
