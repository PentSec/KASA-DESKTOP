package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class DBObjectNotFound extends IOTRuntimeException {
    private static final int ERROR_CODE = -99402;

    public DBObjectNotFound(String str, Throwable th2) {
        super((Integer) (-99402), str, th2);
    }

    public DBObjectNotFound(Throwable th2) {
        super((Integer) (-99402), th2);
    }

    public DBObjectNotFound(String str) {
        super((Integer) (-99402), str);
    }
}
