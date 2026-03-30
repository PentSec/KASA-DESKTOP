package com.tplink.libtpp2prelay.bean.response.cloudrelay;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class RelayResponseParams {

    @c("error_code")
    private int errorCode;

    @c("result")
    private RelayResponseBean result;

    public int getErrorCode() {
        return this.errorCode;
    }

    public RelayResponseBean getResult() {
        return this.result;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public void setResult(RelayResponseBean result) {
        this.result = result;
    }
}
