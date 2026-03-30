package com.mchange.v2.c3p0;

import java.sql.Connection;

/* JADX INFO: loaded from: classes3.dex */
public interface QueryConnectionTester extends ConnectionTester {
    int activeCheckConnection(Connection connection, String str);
}
