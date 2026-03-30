package com.tplink.libtpstreamconnectionsocket.http;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class MediaStreamNullException extends IOException {
    public static final String STREAM_EMPTY_EXCEPTION = "unexpected end of stream";

    public MediaStreamNullException(String message) {
        super(message);
    }

    public MediaStreamNullException(String message, Throwable cause) {
        super(message, cause);
    }

    public MediaStreamNullException(Throwable cause) {
        super(cause);
    }
}
