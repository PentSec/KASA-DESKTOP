package com.tplinkra.kasacare.v2.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class KasaCareGeneralException extends KasaCareException {
    private static final int ERROR_CODE = -99200;

    public KasaCareGeneralException(String str, Throwable th2) {
        super(-99200, str, th2);
    }

    public KasaCareGeneralException(Throwable th2) {
        super((Integer) (-99200), th2);
    }

    public KasaCareGeneralException(String str) {
        super((Integer) (-99200), str);
    }
}
