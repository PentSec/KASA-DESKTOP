package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class InitializationException extends IOTRuntimeException {
    public InitializationException(Integer num, String str, Throwable th2) {
        super(num, str, th2);
    }

    public InitializationException(Integer num, Throwable th2) {
        super(num, th2);
    }

    public InitializationException(Integer num, String str) {
        super(num, str);
    }
}
