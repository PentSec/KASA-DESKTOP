package com.tplinkra.iot.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class DBGeneralException extends DBRuntimeException {
    private static final int ERROR_CODE = -99400;

    public DBGeneralException(String str, Throwable th2) {
        super(-99400, str, th2);
    }

    public DBGeneralException(Throwable th2) {
        super((Integer) (-99400), th2);
    }

    public DBGeneralException(String str) {
        super((Integer) (-99400), str);
    }
}
