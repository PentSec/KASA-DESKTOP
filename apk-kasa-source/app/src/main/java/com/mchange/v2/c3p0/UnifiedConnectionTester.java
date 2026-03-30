package com.mchange.v2.c3p0;

import java.sql.Connection;

/* JADX INFO: loaded from: classes3.dex */
public interface UnifiedConnectionTester extends FullQueryConnectionTester {
    public static final int CONNECTION_IS_INVALID = -1;
    public static final int CONNECTION_IS_OKAY = 0;
    public static final int DATABASE_IS_INVALID = -8;

    @Override // com.mchange.v2.c3p0.ConnectionTester
    int activeCheckConnection(Connection connection);

    @Override // com.mchange.v2.c3p0.QueryConnectionTester
    int activeCheckConnection(Connection connection, String str);

    int activeCheckConnection(Connection connection, String str, Throwable[] thArr);

    int activeCheckConnection(Connection connection, Throwable[] thArr);

    @Override // com.mchange.v2.c3p0.ConnectionTester
    boolean equals(Object obj);

    @Override // com.mchange.v2.c3p0.ConnectionTester
    int hashCode();

    @Override // com.mchange.v2.c3p0.ConnectionTester
    int statusOnException(Connection connection, Throwable th2);

    @Override // com.mchange.v2.c3p0.FullQueryConnectionTester
    int statusOnException(Connection connection, Throwable th2, String str);

    int statusOnException(Connection connection, Throwable th2, String str, Throwable[] thArr);

    int statusOnException(Connection connection, Throwable th2, Throwable[] thArr);
}
