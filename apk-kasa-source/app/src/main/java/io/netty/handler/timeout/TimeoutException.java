package io.netty.handler.timeout;

import io.netty.channel.ChannelException;

/* JADX INFO: loaded from: classes7.dex */
public class TimeoutException extends ChannelException {
    private static final long serialVersionUID = 4673641882869672533L;

    TimeoutException() {
    }

    TimeoutException(boolean z11) {
        super(null, null, z11);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
