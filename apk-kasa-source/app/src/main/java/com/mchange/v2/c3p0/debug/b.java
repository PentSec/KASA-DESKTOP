package com.mchange.v2.c3p0.debug;

import i6.c;
import i6.d;
import i6.g;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.SQLWarning;

/* JADX INFO: compiled from: CloseLoggingConnectionWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends o6.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final g f9826c = d.e(b.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c f9827b;

    public b(Connection connection, c cVar) {
        super(connection);
        this.f9827b = cVar;
    }

    @Override // o6.b, java.sql.Connection, java.lang.AutoCloseable
    public void close() throws SQLException {
        super.close();
        g gVar = f9826c;
        if (gVar.f(this.f9827b)) {
            gVar.i(this.f9827b, "DEBUG: A Connection has closed been close()ed without error.", new SQLWarning("DEBUG STACK TRACE -- Connection.close() was called."));
        }
    }
}
