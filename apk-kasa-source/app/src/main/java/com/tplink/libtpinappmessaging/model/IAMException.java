package com.tplink.libtpinappmessaging.model;

/* JADX INFO: loaded from: classes6.dex */
public class IAMException extends Exception {
    private int errorCode;

    public IAMException(int i11, String str) {
        super(str);
        this.errorCode = i11;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }
}
