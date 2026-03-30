package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class IotEventNotSupportedException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99043;

    public IotEventNotSupportedException(String str, String str2) {
        super((Integer) (-99043), str, str2);
    }

    public IotEventNotSupportedException(String str) {
        this(str, (String) null);
    }

    public IotEventNotSupportedException(String str, Exception exc) {
        super((Integer) (-99043), str, (Throwable) exc);
    }

    public IotEventNotSupportedException(Exception exc) {
        super((Integer) (-99043), (Throwable) exc);
    }
}
