package com.tplink.libtpstreamconnectionsocket.http;

/* JADX INFO: loaded from: classes6.dex */
public class EncryptException extends Exception {
    public static final String EMPTY_EXCEPTION = "psw is error";

    public EncryptException(String message) {
        super(message);
    }

    public EncryptException(String message, Throwable cause) {
        super(message, cause);
    }

    public EncryptException(Throwable cause) {
        super(cause);
    }
}
