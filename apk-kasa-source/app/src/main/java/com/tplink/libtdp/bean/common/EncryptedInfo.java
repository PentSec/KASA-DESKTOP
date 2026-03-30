package com.tplink.libtdp.bean.common;

import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class EncryptedInfo implements Serializable {

    @c("data")
    private String data;

    @c("key")
    private String key;

    @c("sym_schm")
    private String symmetricScheme;

    public String getData() {
        return this.data;
    }

    public String getKey() {
        return this.key;
    }

    public String getSymmetricScheme() {
        return this.symmetricScheme;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setSymmetricScheme(String str) {
        this.symmetricScheme = str;
    }
}
