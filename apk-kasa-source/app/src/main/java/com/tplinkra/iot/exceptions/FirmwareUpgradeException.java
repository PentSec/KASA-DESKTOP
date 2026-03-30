package com.tplinkra.iot.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class FirmwareUpgradeException extends IOTRuntimeException {
    public static final int ERROR_CODE = -99014;

    public FirmwareUpgradeException(String str) {
        super((Integer) (-99014), str);
    }

    public FirmwareUpgradeException(int i11, String str) {
        super(Integer.valueOf(i11), str);
    }

    public FirmwareUpgradeException(String str, Exception exc) {
        super((Integer) (-99014), str, (Throwable) exc);
    }

    public FirmwareUpgradeException(Exception exc) {
        super((Integer) (-99014), (Throwable) exc);
    }
}
