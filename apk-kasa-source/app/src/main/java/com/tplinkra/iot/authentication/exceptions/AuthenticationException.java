package com.tplinkra.iot.authentication.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class AuthenticationException extends IOTRuntimeException {
    public AuthenticationException(Integer num, String str, Throwable th2) {
        super(num, str, th2);
    }

    public AuthenticationException(Integer num, Throwable th2) {
        super(num, th2);
    }

    public AuthenticationException(Integer num, String str) {
        super(num, str);
    }
}
