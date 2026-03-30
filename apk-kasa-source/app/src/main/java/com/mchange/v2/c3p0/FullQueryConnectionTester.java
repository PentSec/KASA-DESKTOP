package com.mchange.v2.c3p0;

import java.sql.Connection;

/* JADX INFO: loaded from: classes3.dex */
public interface FullQueryConnectionTester extends QueryConnectionTester {
    int statusOnException(Connection connection, Throwable th2, String str);
}
