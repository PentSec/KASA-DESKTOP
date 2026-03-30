package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class InvalidIotEventException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99041;

    public InvalidIotEventException(String str, String str2) {
        super((Integer) (-99041), str, str2);
    }

    public InvalidIotEventException(String str) {
        this(str, (String) null);
    }

    public InvalidIotEventException(String str, Exception exc) {
        super((Integer) (-99041), str, (Throwable) exc);
    }

    public InvalidIotEventException(Exception exc) {
        super((Integer) (-99041), (Throwable) exc);
    }
}
