package com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params;

import com.tplink.libutility.Base64TypeAdapter;
import z3.b;

/* JADX INFO: loaded from: classes6.dex */
public class UserNameParams {

    @b(Base64TypeAdapter.class)
    private String username;

    public UserNameParams(String str) {
        this.username = str;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
