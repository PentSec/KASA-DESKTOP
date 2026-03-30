package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class UnauthorizedException extends IOTRuntimeException {
    private static final int ERROR_CODE = -20651;

    public UnauthorizedException(String str, Throwable th2) {
        super((Integer) (-20651), str, th2);
    }

    public UnauthorizedException(Throwable th2) {
        super((Integer) (-20651), th2);
    }

    public UnauthorizedException(String str) {
        super((Integer) (-20651), str);
    }
}
