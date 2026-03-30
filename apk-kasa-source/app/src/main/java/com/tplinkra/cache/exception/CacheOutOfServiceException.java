package com.tplinkra.cache.exception;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes4.dex */
public class CacheOutOfServiceException extends IOTRuntimeException {
    private static final int errorCode = -99026;

    public CacheOutOfServiceException(String str, Throwable th2) {
        super((Integer) (-99026), str, th2);
    }

    public CacheOutOfServiceException(Throwable th2) {
        super((Integer) (-99026), th2);
    }

    public CacheOutOfServiceException(String str) {
        super((Integer) (-99026), str);
    }
}
