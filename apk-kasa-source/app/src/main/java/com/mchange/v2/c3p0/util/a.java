package com.mchange.v2.c3p0.util;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.sql.ConnectionEvent;
import javax.sql.ConnectionEventListener;
import javax.sql.PooledConnection;

/* JADX INFO: compiled from: ConnectionEventSupport.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    PooledConnection f10085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    HashSet f10086b = new HashSet();

    public a(PooledConnection pooledConnection) {
        this.f10085a = pooledConnection;
    }

    public synchronized void a(ConnectionEventListener connectionEventListener) {
        this.f10086b.add(connectionEventListener);
    }

    public void b() {
        Set set;
        synchronized (this) {
            set = (Set) this.f10086b.clone();
        }
        ConnectionEvent connectionEvent = new ConnectionEvent(this.f10085a);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((ConnectionEventListener) it.next()).connectionClosed(connectionEvent);
        }
    }

    public void c(SQLException sQLException) {
        Set set;
        synchronized (this) {
            set = (Set) this.f10086b.clone();
        }
        ConnectionEvent connectionEvent = new ConnectionEvent(this.f10085a, sQLException);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((ConnectionEventListener) it.next()).connectionErrorOccurred(connectionEvent);
        }
    }

    public synchronized void d(ConnectionEventListener connectionEventListener) {
        this.f10086b.remove(connectionEventListener);
    }
}
