package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class InvalidRequestException extends IOTRuntimeException {
    private static final int ERROR_CODE = -20104;

    public InvalidRequestException(String str, String str2) {
        super((Integer) (-20104), str, str2);
    }

    public InvalidRequestException(String str) {
        this(str, (String) null);
    }

    public InvalidRequestException(String str, Exception exc) {
        super((Integer) (-20104), str, (Throwable) exc);
    }

    public InvalidRequestException(Exception exc) {
        super((Integer) (-20104), (Throwable) exc);
    }
}
