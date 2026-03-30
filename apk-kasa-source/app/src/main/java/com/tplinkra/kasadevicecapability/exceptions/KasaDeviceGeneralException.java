package com.tplinkra.kasadevicecapability.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class KasaDeviceGeneralException extends KasaDeviceException {
    private static final int ERROR_CODE = -99900;

    public KasaDeviceGeneralException(String str, Throwable th2) {
        super(-99900, str, th2);
    }

    public KasaDeviceGeneralException(Throwable th2) {
        super((Integer) (-99900), th2);
    }

    public KasaDeviceGeneralException(String str) {
        super((Integer) (-99900), str);
    }
}
