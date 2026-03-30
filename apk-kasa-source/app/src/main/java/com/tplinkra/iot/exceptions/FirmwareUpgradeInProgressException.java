package com.tplinkra.iot.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class FirmwareUpgradeInProgressException extends IOTException {
    public static final int ERROR_CODE = -99015;

    public FirmwareUpgradeInProgressException(String str) {
        super((Integer) (-99015), str);
    }

    public FirmwareUpgradeInProgressException(String str, Exception exc) {
        super(-99015, str, exc);
    }

    public FirmwareUpgradeInProgressException(Exception exc) {
        super((Integer) (-99015), exc);
    }
}
