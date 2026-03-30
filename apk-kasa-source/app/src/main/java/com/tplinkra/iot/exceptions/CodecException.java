package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class CodecException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99000;

    public CodecException(String str, Throwable th2) {
        super((Integer) (-99000), str, th2);
    }

    public CodecException(Throwable th2) {
        super((Integer) (-99000), th2);
    }

    public CodecException(String str) {
        super((Integer) (-99000), str);
    }
}
