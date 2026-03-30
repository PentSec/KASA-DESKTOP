package com.tplinkra.factory.device;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class UnknownDeviceException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99004;

    public UnknownDeviceException(String str) {
        super((Integer) (-99004), str);
    }

    public UnknownDeviceException(String str, Exception exc) {
        super((Integer) (-99004), str, (Throwable) exc);
    }

    public UnknownDeviceException(Exception exc) {
        super((Integer) (-99004), (Throwable) exc);
    }
}
