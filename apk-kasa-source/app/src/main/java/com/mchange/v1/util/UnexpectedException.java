package com.mchange.v1.util;

import com.mchange.lang.PotentiallySecondaryRuntimeException;

/* JADX INFO: loaded from: classes2.dex */
public class UnexpectedException extends PotentiallySecondaryRuntimeException {
    public UnexpectedException(String str, Throwable th2) {
        super(str, th2);
    }

    public UnexpectedException(Throwable th2) {
        super(th2);
    }

    public UnexpectedException(String str) {
        super(str);
    }

    public UnexpectedException() {
    }

    public UnexpectedException(Throwable th2, String str) {
        this(str, th2);
    }
}
