package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class OutOfTimeException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99038;
    private static String msg = "failed due to invalid time of action : ";

    public OutOfTimeException(String str, Throwable th2) {
        super((Integer) (-99038), msg + str, th2);
    }

    public OutOfTimeException(Throwable th2) {
        super((Integer) (-99038), th2);
    }

    public OutOfTimeException(String str) {
        super((Integer) (-99038), msg + str);
    }

    public OutOfTimeException(String str, String str2) {
        super((Integer) (-99038), msg + str, str2);
    }
}
