package com.mchange.v2.c3p0.test;

import com.mchange.v2.c3p0.QueryConnectionTester;
import i6.c;
import i6.d;
import i6.g;
import java.sql.Connection;

/* JADX INFO: loaded from: classes3.dex */
public final class AlwaysFailConnectionTester implements QueryConnectionTester {
    static final g logger = d.e(AlwaysFailConnectionTester.class);

    public AlwaysFailConnectionTester() {
        logger.i(c.f77867l, "Instantiated: " + this, new Exception("Instantiation Stack Trace."));
    }

    @Override // com.mchange.v2.c3p0.ConnectionTester
    public int activeCheckConnection(Connection connection) {
        logger.a(this + ": activeCheckConnection(Connection c)");
        return -1;
    }

    @Override // com.mchange.v2.c3p0.ConnectionTester
    public boolean equals(Object obj) {
        return obj instanceof AlwaysFailConnectionTester;
    }

    @Override // com.mchange.v2.c3p0.ConnectionTester
    public int hashCode() {
        return 1;
    }

    @Override // com.mchange.v2.c3p0.ConnectionTester
    public int statusOnException(Connection connection, Throwable th2) {
        logger.a(this + ": statusOnException(Connection c, Throwable t)");
        return -1;
    }

    @Override // com.mchange.v2.c3p0.QueryConnectionTester
    public int activeCheckConnection(Connection connection, String str) {
        logger.a(this + ": activeCheckConnection(Connection c, String preferredTestQuery)");
        return -1;
    }
}
