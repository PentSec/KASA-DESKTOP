package com.tplinkra.devicegroups.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceGroupsGeneralException extends DeviceGroupsException {
    private static final int ERROR_CODE = -99950;

    public DeviceGroupsGeneralException(String str, Throwable th2) {
        super(-99950, str, th2);
    }

    public DeviceGroupsGeneralException(Throwable th2) {
        super((Integer) (-99950), th2);
    }

    public DeviceGroupsGeneralException(String str) {
        super((Integer) (-99950), str);
    }
}
