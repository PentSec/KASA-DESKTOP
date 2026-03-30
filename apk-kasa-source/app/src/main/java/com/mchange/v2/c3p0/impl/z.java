package com.mchange.v2.c3p0.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Set;

/* JADX INFO: compiled from: SetManagedResultSet.java */
/* JADX INFO: loaded from: classes3.dex */
abstract class z extends o6.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Set f10084b;

    z(Set set) {
        this.f10084b = set;
    }

    public synchronized void c(ResultSet resultSet) {
        this.f83943a = resultSet;
        this.f10084b.add(resultSet);
    }

    @Override // java.sql.ResultSet, java.lang.AutoCloseable
    public synchronized void close() throws SQLException {
        ResultSet resultSet = this.f83943a;
        if (resultSet != null) {
            resultSet.close();
            this.f10084b.remove(this.f83943a);
            this.f83943a = null;
        }
    }

    z(ResultSet resultSet, Set set) {
        super(resultSet);
        this.f10084b = set;
    }
}
