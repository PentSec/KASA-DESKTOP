package com.mchange.v2.resourcepool;

/* JADX INFO: loaded from: classes3.dex */
public class TimeoutException extends ResourcePoolException {
    public TimeoutException(String str, Throwable th2) {
        super(str, th2);
    }

    public TimeoutException(Throwable th2) {
        super(th2);
    }

    public TimeoutException(String str) {
        super(str);
    }

    public TimeoutException() {
    }
}
