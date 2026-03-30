package com.j256.ormlite.misc;

import java.sql.SQLException;

/* JADX INFO: loaded from: classes2.dex */
public class SqlExceptionUtil {
    private SqlExceptionUtil() {
    }

    public static SQLException create(String str, Throwable th2) {
        SQLException sQLException = new SQLException(str);
        sQLException.initCause(th2);
        return sQLException;
    }
}
