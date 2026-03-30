package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class IOTEventRuntimeException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99042;

    public IOTEventRuntimeException(String str, Exception exc) {
        super((Integer) (-99042), str, (Throwable) exc);
    }

    public IOTEventRuntimeException(Exception exc) {
        super((Integer) (-99042), (Throwable) exc);
    }

    public IOTEventRuntimeException(String str) {
        super((Integer) (-99042), str);
    }

    public IOTEventRuntimeException(String str, String str2) {
        super((Integer) (-99042), str, str2);
    }
}
