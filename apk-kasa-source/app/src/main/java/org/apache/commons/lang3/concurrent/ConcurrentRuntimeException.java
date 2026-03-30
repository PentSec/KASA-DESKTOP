package org.apache.commons.lang3.concurrent;

/* JADX INFO: loaded from: classes8.dex */
public class ConcurrentRuntimeException extends RuntimeException {
    private static final long serialVersionUID = -6582182735562919670L;

    protected ConcurrentRuntimeException() {
    }

    public ConcurrentRuntimeException(Throwable th2) {
        super(a.a(th2));
    }

    public ConcurrentRuntimeException(String str, Throwable th2) {
        super(str, a.a(th2));
    }
}
