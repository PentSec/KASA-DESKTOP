package org.apache.commons.lang;

import org.apache.commons.lang.exception.NestableRuntimeException;

/* JADX INFO: loaded from: classes8.dex */
public class SerializationException extends NestableRuntimeException {
    private static final long serialVersionUID = 4029025366392702726L;

    public SerializationException() {
    }

    public SerializationException(String str) {
        super(str);
    }

    public SerializationException(Throwable th2) {
        super(th2);
    }

    public SerializationException(String str, Throwable th2) {
        super(str, th2);
    }
}
