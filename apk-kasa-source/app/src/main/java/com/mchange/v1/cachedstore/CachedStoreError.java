package com.mchange.v1.cachedstore;

import com.mchange.lang.PotentiallySecondaryError;

/* JADX INFO: loaded from: classes2.dex */
public class CachedStoreError extends PotentiallySecondaryError {
    public CachedStoreError(String str, Throwable th2) {
        super(str, th2);
    }

    public CachedStoreError(Throwable th2) {
        super(th2);
    }

    public CachedStoreError(String str) {
        super(str);
    }

    public CachedStoreError() {
    }
}
