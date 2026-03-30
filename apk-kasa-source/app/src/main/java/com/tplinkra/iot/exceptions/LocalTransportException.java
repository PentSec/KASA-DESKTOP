package com.tplinkra.iot.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class LocalTransportException extends TransportException {
    public LocalTransportException(Integer num, String str) {
        super(num, str);
    }

    public LocalTransportException(Integer num, String str, Exception exc) {
        super(num, str, exc);
    }

    public LocalTransportException(Integer num, Exception exc) {
        super(num, exc);
    }
}
