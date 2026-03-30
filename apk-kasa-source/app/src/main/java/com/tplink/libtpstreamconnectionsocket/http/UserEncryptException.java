package com.tplink.libtpstreamconnectionsocket.http;

/* JADX INFO: loaded from: classes6.dex */
public class UserEncryptException extends Exception {
    public static final String EMPTY_EXCEPTION = "psw is error";

    public UserEncryptException(String message) {
        super(message);
    }

    public UserEncryptException(String message, Throwable cause) {
        super(message, cause);
    }

    public UserEncryptException(Throwable cause) {
        super(cause);
    }
}
