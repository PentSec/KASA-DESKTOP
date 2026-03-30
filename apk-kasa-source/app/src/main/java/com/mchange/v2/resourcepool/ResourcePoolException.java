package com.mchange.v2.resourcepool;

import com.mchange.lang.PotentiallySecondaryException;

/* JADX INFO: loaded from: classes3.dex */
public class ResourcePoolException extends PotentiallySecondaryException {
    public ResourcePoolException(String str, Throwable th2) {
        super(str, th2);
    }

    public ResourcePoolException(Throwable th2) {
        super(th2);
    }

    public ResourcePoolException(String str) {
        super(str);
    }

    public ResourcePoolException() {
    }
}
