package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class IOTIOException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99006;

    public IOTIOException(String str, Throwable th2) {
        super((Integer) (-99006), str, th2);
    }

    public IOTIOException(Throwable th2) {
        super((Integer) (-99006), th2);
    }
}
