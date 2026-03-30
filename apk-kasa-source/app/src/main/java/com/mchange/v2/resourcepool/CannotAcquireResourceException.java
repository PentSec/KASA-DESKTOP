package com.mchange.v2.resourcepool;

/* JADX INFO: loaded from: classes3.dex */
public class CannotAcquireResourceException extends ResourcePoolException {
    public CannotAcquireResourceException(String str, Throwable th2) {
        super(str, th2);
    }

    public CannotAcquireResourceException(Throwable th2) {
        super(th2);
    }

    public CannotAcquireResourceException(String str) {
        super(str);
    }

    public CannotAcquireResourceException() {
    }
}
