package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class DBObjectLimitReachedException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99404;

    public DBObjectLimitReachedException(String str, String str2) {
        super((Integer) (-99404), str, str2);
    }

    public DBObjectLimitReachedException(String str) {
        this(str, (String) null);
    }

    public DBObjectLimitReachedException(String str, Exception exc) {
        super((Integer) (-99404), str, (Throwable) exc);
    }

    public DBObjectLimitReachedException(Exception exc) {
        super((Integer) (-99404), (Throwable) exc);
    }
}
