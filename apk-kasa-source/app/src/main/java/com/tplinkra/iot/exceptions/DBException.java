package com.tplinkra.iot.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class DBException extends IOTException {
    public DBException(Integer num, String str) {
        super(num, str);
    }

    public DBException(Integer num, String str, Exception exc) {
        super(num, str, exc);
    }

    public DBException(Integer num, Exception exc) {
        super(num, exc);
    }
}
