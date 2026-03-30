package com.mchange.v2.c3p0.impl;

import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.PooledConnection;

/* JADX INFO: compiled from: AbstractC3P0PooledConnection.java */
/* JADX INFO: loaded from: classes3.dex */
abstract class a implements PooledConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f9839a = new Object();

    a() {
    }

    abstract void a(boolean z11) throws SQLException;

    abstract Connection b();

    abstract void c(d6.c cVar);
}
