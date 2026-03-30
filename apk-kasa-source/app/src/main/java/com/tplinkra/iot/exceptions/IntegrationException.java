package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class IntegrationException extends IOTRuntimeException {
    public static final int ERROR_CODE = -99016;

    public IntegrationException(String str, Throwable th2) {
        super((Integer) (-99016), str, th2);
    }

    public IntegrationException(Throwable th2) {
        super((Integer) (-99016), th2);
    }

    public IntegrationException(String str) {
        super((Integer) (-99016), str);
    }
}
