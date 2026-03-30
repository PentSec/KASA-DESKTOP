package com.mchange.v1.util;

import com.mchange.lang.PotentiallySecondaryException;

/* JADX INFO: loaded from: classes2.dex */
public class UnreliableIteratorException extends PotentiallySecondaryException {
    public UnreliableIteratorException(String str, Throwable th2) {
        super(str, th2);
    }

    public UnreliableIteratorException(Throwable th2) {
        super(th2);
    }

    public UnreliableIteratorException(String str) {
        super(str);
    }

    public UnreliableIteratorException() {
    }
}
