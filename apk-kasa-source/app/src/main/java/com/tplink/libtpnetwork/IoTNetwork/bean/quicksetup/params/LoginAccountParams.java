package com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params;

import com.tplink.libutility.Base64TypeAdapter;
import z3.b;

/* JADX INFO: loaded from: classes6.dex */
public class LoginAccountParams {

    @b(Base64TypeAdapter.class)
    private String password;

    @b(Base64TypeAdapter.class)
    private String username;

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
}
