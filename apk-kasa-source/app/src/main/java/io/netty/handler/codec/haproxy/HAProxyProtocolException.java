package io.netty.handler.codec.haproxy;

import io.netty.handler.codec.DecoderException;

/* JADX INFO: loaded from: classes7.dex */
public class HAProxyProtocolException extends DecoderException {
    private static final long serialVersionUID = 713710864325167351L;

    public HAProxyProtocolException() {
    }

    public HAProxyProtocolException(String str, Throwable th2) {
        super(str, th2);
    }

    public HAProxyProtocolException(String str) {
        super(str);
    }

    public HAProxyProtocolException(Throwable th2) {
        super(th2);
    }
}
