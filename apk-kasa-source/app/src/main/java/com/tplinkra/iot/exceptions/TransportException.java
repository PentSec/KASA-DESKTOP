package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class TransportException extends IOTRuntimeException {
    public TransportException(Integer num, String str) {
        super(num, str);
    }

    public TransportException(Integer num, String str, Exception exc) {
        super(num, str, exc);
    }

    public TransportException(Integer num, Exception exc) {
        super(num, exc);
    }
}
