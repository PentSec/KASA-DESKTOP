package org.apache.commons.lang.exception;

/* JADX INFO: loaded from: classes8.dex */
public class CloneFailedException extends NestableRuntimeException {
    private static final long serialVersionUID = 20091223;

    public CloneFailedException(String str) {
        super(str);
    }

    public CloneFailedException(Throwable th2) {
        super(th2);
    }

    public CloneFailedException(String str, Throwable th2) {
        super(str, th2);
    }
}
