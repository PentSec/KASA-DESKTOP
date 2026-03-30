package com.tplinkra.tpcommon.discovery.tdp;

import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class TDPResult<T> {

    @c("error_code")
    private int errorCode;
    private T result;

    public TDPResult() {
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public T getResult() {
        return this.result;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public void setResult(T t11) {
        this.result = t11;
    }

    public TDPResult(T t11) {
        this.result = t11;
    }
}
