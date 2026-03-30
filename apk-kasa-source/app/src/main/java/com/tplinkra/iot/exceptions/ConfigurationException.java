package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class ConfigurationException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99009;

    public ConfigurationException(String str, Throwable th2) {
        super((Integer) (-99009), str, th2);
    }

    public ConfigurationException(Throwable th2) {
        super((Integer) (-99009), th2);
    }

    public ConfigurationException(String str) {
        super((Integer) (-99009), str);
    }
}
