package com.mchange.v2.c3p0.impl;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Set;

/* JADX INFO: compiled from: NullStatementSetManagedResultSet.java */
/* JADX INFO: loaded from: classes3.dex */
final class v extends z {
    v(ResultSet resultSet, Set set) {
        super(resultSet, set);
    }

    @Override // o6.e, java.sql.ResultSet
    public Statement getStatement() {
        return null;
    }
}
