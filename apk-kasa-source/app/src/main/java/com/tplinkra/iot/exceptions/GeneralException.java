package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.ExceptionUtils;
import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class GeneralException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99000;

    public GeneralException(String str, Throwable th2) {
        super(Integer.valueOf(ExceptionUtils.d(th2, -99000)), str, th2);
    }

    public GeneralException(String str, String str2) {
        super((Integer) (-99000), str, str2);
    }

    public GeneralException(Throwable th2) {
        super(Integer.valueOf(ExceptionUtils.d(th2, -99000)), th2);
    }

    public GeneralException(String str) {
        super((Integer) (-99000), str);
    }
}
