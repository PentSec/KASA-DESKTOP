package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class ForbiddenException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99106;

    public ForbiddenException(String str, Throwable th2) {
        super((Integer) (-99106), str, th2);
    }

    public ForbiddenException(Throwable th2) {
        super((Integer) (-99106), th2);
    }

    public ForbiddenException(String str) {
        super((Integer) (-99106), str);
    }
}
