package org.apache.commons.lang;

import org.apache.commons.lang.exception.NestableRuntimeException;

/* JADX INFO: loaded from: classes8.dex */
public class UnhandledException extends NestableRuntimeException {
    private static final long serialVersionUID = 1832101364842773720L;

    public UnhandledException(Throwable th2) {
        super(th2);
    }

    public UnhandledException(String str, Throwable th2) {
        super(str, th2);
    }
}
