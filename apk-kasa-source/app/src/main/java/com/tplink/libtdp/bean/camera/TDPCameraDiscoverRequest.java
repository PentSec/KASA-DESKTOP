package com.tplink.libtdp.bean.camera;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class TDPCameraDiscoverRequest {

    @c("params")
    private Param param;

    public static class Param {

        @c("rsa_key")
        private String rsaKey;

        Param(String str) {
            this.rsaKey = str;
        }
    }

    public TDPCameraDiscoverRequest(String str) {
        this.param = new Param(str);
    }
}
