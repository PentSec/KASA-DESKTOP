package com.mchange.v2.util;

import h6.e;

/* JADX INFO: loaded from: classes3.dex */
public class ResourceClosedException extends RuntimeException {
    Throwable rootCause;

    public ResourceClosedException(String str, Throwable th2) {
        super(str);
        setRootCause(th2);
    }

    private void setRootCause(Throwable th2) {
        this.rootCause = th2;
        if (e.c()) {
            initCause(th2);
        }
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.rootCause;
    }

    public ResourceClosedException(Throwable th2) {
        setRootCause(th2);
    }

    public ResourceClosedException(String str) {
        super(str);
    }

    public ResourceClosedException() {
    }
}
