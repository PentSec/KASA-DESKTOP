package com.tplink.libtpp2prelay.bean.response.redirect;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class RelayRedirectRespB {

    @c("error_code")
    private int error_code;

    @c("result")
    private RelayRedirectRespA result;

    public int getError_code() {
        return this.error_code;
    }

    public RelayRedirectRespA getResult() {
        return this.result;
    }

    public void setError_code(int error_code) {
        this.error_code = error_code;
    }

    public void setResult(RelayRedirectRespA result) {
        this.result = result;
    }
}
