package com.tplinkra.db.android.exceptions;

import com.tplinkra.iot.exceptions.DBRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class SceneNotFoundException extends DBRuntimeException {
    private static final int ERROR_CODE = -99012;

    public SceneNotFoundException(String str, Throwable th2) {
        super(-99012, str, th2);
    }

    public SceneNotFoundException(Throwable th2) {
        super((Integer) (-99012), th2);
    }

    public SceneNotFoundException(String str) {
        super((Integer) (-99012), str);
    }
}
