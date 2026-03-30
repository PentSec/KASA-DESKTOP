package com.mchange.v1.db.sql;

import i6.d;
import i6.g;
import java.sql.SQLException;
import java.sql.Statement;

/* JADX INFO: compiled from: StatementUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f9798a = d.e(c.class);

    private c() {
    }

    public static boolean a(Statement statement) {
        if (statement == null) {
            return true;
        }
        try {
            statement.close();
            return true;
        } catch (SQLException e11) {
            if (!f9798a.f(i6.c.f77867l)) {
                return false;
            }
            f9798a.i(i6.c.f77867l, "Statement close FAILED.", e11);
            return false;
        }
    }
}
