package com.mchange.v2.c3p0;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.SQLWarning;

/* JADX INFO: compiled from: SQLWarnings.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final i6.g f9832a = i6.d.e(g.class);

    public static void a(Connection connection) throws SQLException {
        if (f9832a.f(i6.c.f77864i)) {
            for (SQLWarning warnings = connection.getWarnings(); warnings != null; warnings = warnings.getNextWarning()) {
                f9832a.i(i6.c.f77864i, warnings.getMessage(), warnings);
            }
        }
        connection.clearWarnings();
    }
}
