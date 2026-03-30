package com.mchange.v1.db.sql;

import i6.d;
import i6.g;
import java.sql.Connection;
import java.sql.SQLException;

/* JADX INFO: compiled from: ConnectionUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f9796a = d.e(a.class);

    private a() {
    }

    public static boolean a(Connection connection) {
        if (connection == null) {
            return true;
        }
        try {
            connection.close();
            return true;
        } catch (SQLException e11) {
            if (!f9796a.f(i6.c.f77867l)) {
                return false;
            }
            f9796a.i(i6.c.f77867l, "Connection close FAILED.", e11);
            return false;
        }
    }
}
