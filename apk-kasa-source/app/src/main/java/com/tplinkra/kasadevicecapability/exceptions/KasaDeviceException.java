package com.tplinkra.kasadevicecapability.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class KasaDeviceException extends IOTRuntimeException {
    public KasaDeviceException(Integer num, String str, Throwable th2) {
        super(num, str, th2);
    }

    public KasaDeviceException(Integer num, Throwable th2) {
        super(num, th2);
    }

    public KasaDeviceException(Integer num, String str) {
        super(num, str);
    }
}
