package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class UnsupportedCapabilityException extends IOTRuntimeException {
    public static final int ERROR_CODE = -99001;

    public UnsupportedCapabilityException(String str) {
        super((Integer) (-99001), str);
    }
}
