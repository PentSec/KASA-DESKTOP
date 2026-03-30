package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class FFSException extends IOTRuntimeException {
    private static final int defaultErrorCode = -98600;

    public FFSException(String str, Throwable th2) {
        super((Integer) (-98600), str, th2);
    }

    public FFSException(Throwable th2) {
        super((Integer) (-98600), th2);
    }

    public FFSException(String str) {
        super((Integer) (-98600), str);
    }

    public FFSException(String str, String str2) {
        super((Integer) (-98600), str, str2);
    }

    public FFSException(Integer num, String str) {
        super(num, str);
    }

    public FFSException(Integer num, String str, String str2) {
        super(num, str, str2);
    }

    public FFSException(Integer num, String str, Throwable th2) {
        super(num, str, th2);
    }

    public FFSException(Integer num, Throwable th2) {
        super(num, th2);
    }
}
