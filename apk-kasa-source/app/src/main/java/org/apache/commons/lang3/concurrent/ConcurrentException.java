package org.apache.commons.lang3.concurrent;

/* JADX INFO: loaded from: classes8.dex */
public class ConcurrentException extends Exception {
    private static final long serialVersionUID = 6622707671812226130L;

    protected ConcurrentException() {
    }

    public ConcurrentException(Throwable th2) {
        super(a.a(th2));
    }

    public ConcurrentException(String str, Throwable th2) {
        super(str, a.a(th2));
    }
}
