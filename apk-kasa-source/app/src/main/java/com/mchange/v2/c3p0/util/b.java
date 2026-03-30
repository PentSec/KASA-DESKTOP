package com.mchange.v2.c3p0.util;

import java.util.HashSet;
import javax.sql.PooledConnection;
import javax.sql.StatementEventListener;

/* JADX INFO: compiled from: StatementEventSupport.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    PooledConnection f10087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    HashSet f10088b = new HashSet();

    public b(PooledConnection pooledConnection) {
        this.f10087a = pooledConnection;
    }

    public synchronized void a(StatementEventListener statementEventListener) {
        this.f10088b.add(statementEventListener);
    }

    public synchronized void b(StatementEventListener statementEventListener) {
        this.f10088b.remove(statementEventListener);
    }
}
