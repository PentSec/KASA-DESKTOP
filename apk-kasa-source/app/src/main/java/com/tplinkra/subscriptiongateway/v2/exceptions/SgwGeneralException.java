package com.tplinkra.subscriptiongateway.v2.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class SgwGeneralException extends SgwException {
    private static final int ERROR_CODE = -99500;

    public SgwGeneralException(String str, Throwable th2) {
        super(-99500, str, th2);
    }

    public SgwGeneralException(Throwable th2) {
        super((Integer) (-99500), th2);
    }

    public SgwGeneralException(String str) {
        super((Integer) (-99500), str);
    }
}
