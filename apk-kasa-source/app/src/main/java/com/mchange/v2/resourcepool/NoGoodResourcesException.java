package com.mchange.v2.resourcepool;

/* JADX INFO: loaded from: classes3.dex */
public class NoGoodResourcesException extends ResourcePoolException {
    public NoGoodResourcesException(String str, Throwable th2) {
        super(str, th2);
    }

    public NoGoodResourcesException(Throwable th2) {
        super(th2);
    }

    public NoGoodResourcesException(String str) {
        super(str);
    }

    public NoGoodResourcesException() {
    }
}
