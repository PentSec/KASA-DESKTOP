package com.tplinkra.kasacare.v2.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class KasaCareException extends IOTRuntimeException {
    public KasaCareException(Integer num, String str, Throwable th2) {
        super(num, str, th2);
    }

    public KasaCareException(Integer num, Throwable th2) {
        super(num, th2);
    }

    public KasaCareException(Integer num, String str) {
        super(num, str);
    }
}
