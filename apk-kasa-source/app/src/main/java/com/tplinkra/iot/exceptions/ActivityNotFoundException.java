package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class ActivityNotFoundException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99032;

    public ActivityNotFoundException(String str, String str2) {
        super((Integer) (-99032), str, str2);
    }

    public ActivityNotFoundException(String str) {
        this(str, (String) null);
    }

    public ActivityNotFoundException(String str, Exception exc) {
        super((Integer) (-99032), str, (Throwable) exc);
    }

    public ActivityNotFoundException(Exception exc) {
        super((Integer) (-99032), (Throwable) exc);
    }
}
