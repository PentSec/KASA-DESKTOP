package com.tplink.libtdp.bean.camera;

import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class TapoCameraEncryptScheme implements Serializable {

    @c("is_support_https")
    private boolean isSupportHttps;

    public boolean isSupportHttps() {
        return this.isSupportHttps;
    }

    public void setSupportHttps(boolean z11) {
        this.isSupportHttps = z11;
    }
}
