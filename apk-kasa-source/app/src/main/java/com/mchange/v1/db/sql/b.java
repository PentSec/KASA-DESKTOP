package com.mchange.v1.db.sql;

import i6.d;
import i6.g;
import java.sql.ResultSet;
import java.sql.SQLException;

/* JADX INFO: compiled from: ResultSetUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f9797a = d.e(b.class);

    private b() {
    }

    public static boolean a(ResultSet resultSet) {
        if (resultSet == null) {
            return true;
        }
        try {
            resultSet.close();
            return true;
        } catch (SQLException e11) {
            if (!f9797a.f(i6.c.f77867l)) {
                return false;
            }
            f9797a.i(i6.c.f77867l, "ResultSet close FAILED.", e11);
            return false;
        }
    }
}
