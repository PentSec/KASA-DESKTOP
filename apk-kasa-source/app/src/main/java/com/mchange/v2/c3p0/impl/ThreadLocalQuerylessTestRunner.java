package com.mchange.v2.c3p0.impl;

import com.mchange.v2.c3p0.impl.DefaultConnectionTester;
import java.sql.Connection;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: DefaultConnectionTester.java */
/* JADX INFO: loaded from: classes3.dex */
class ThreadLocalQuerylessTestRunner implements DefaultConnectionTester.QuerylessTestRunner {
    static final i6.g logger = DefaultConnectionTester.logger;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f9837a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class[] f9838b = {Integer.TYPE};

    /* JADX INFO: compiled from: DefaultConnectionTester.java */
    static class a extends ThreadLocal {
        a() {
        }

        @Override // java.lang.ThreadLocal
        protected Object initialValue() {
            return new WeakHashMap();
        }
    }

    ThreadLocalQuerylessTestRunner() {
    }

    private static Map a() {
        return (Map) f9837a.get();
    }

    private static DefaultConnectionTester.QuerylessTestRunner b(Class cls) {
        try {
            cls.getDeclaredMethod("isValid", f9838b);
            return DefaultConnectionTester.IS_VALID;
        } catch (NoSuchMethodException unused) {
            return DefaultConnectionTester.METADATA_TABLESEARCH;
        } catch (SecurityException unused2) {
            i6.g gVar = logger;
            i6.c cVar = i6.c.f77867l;
            if (gVar.f(cVar)) {
                gVar.h(cVar, "Huh? SecurityException while reflectively checking for " + cls.getName() + ".isValid(). Defaulting to traditional (slow) queryless test.");
            }
            return DefaultConnectionTester.METADATA_TABLESEARCH;
        }
    }

    @Override // com.mchange.v2.c3p0.impl.DefaultConnectionTester.QuerylessTestRunner
    public int activeCheckConnectionNoQuery(Connection connection, Throwable[] thArr) {
        Map mapA = a();
        Class<?> cls = connection.getClass();
        DefaultConnectionTester.QuerylessTestRunner querylessTestRunnerB = (DefaultConnectionTester.QuerylessTestRunner) mapA.get(cls);
        if (querylessTestRunnerB == null) {
            querylessTestRunnerB = b(cls);
            mapA.put(cls, querylessTestRunnerB);
        }
        return querylessTestRunnerB.activeCheckConnectionNoQuery(connection, thArr);
    }
}
