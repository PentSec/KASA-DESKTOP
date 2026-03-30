package com.mchange.v2.c3p0.debug;

import i6.c;
import i6.d;
import i6.g;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.SQLWarning;

/* JADX INFO: compiled from: AfterCloseLoggingConnectionWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends o6.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final g f9823b = d.e(a.class);

    /* JADX INFO: renamed from: com.mchange.v2.c3p0.debug.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AfterCloseLoggingConnectionWrapper.java */
    private static class C0178a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Connection f9824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile SQLWarning f9825b = null;

        C0178a(Connection connection) {
            this.f9824a = connection;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if ("close".equals(method.getName()) && this.f9825b == null) {
                this.f9825b = new SQLWarning("DEBUG STACK TRACE -- " + this.f9824a + ".close() first-call stack trace.");
            } else if (this.f9825b != null) {
                g gVar = a.f9823b;
                c cVar = c.f77864i;
                if (gVar.f(cVar)) {
                    gVar.h(cVar, String.format("Method '%s' called after call to Connection close().", method));
                }
                c cVar2 = c.f77861f;
                if (gVar.f(cVar2)) {
                    gVar.i(cVar2, "After-close() method call stack trace:", new SQLWarning("DEBUG STACK TRACE -- ILLEGAL use of " + this.f9824a + " after call to close()."));
                    gVar.i(cVar2, "Original close() call stack trace:", this.f9825b);
                }
            }
            return method.invoke(this.f9824a, objArr);
        }
    }

    public static Connection b(Connection connection) {
        try {
            return (Connection) l6.a.a(a.class.getClassLoader(), Connection.class).newInstance(new C0178a(connection));
        } catch (Exception e11) {
            g gVar = f9823b;
            c cVar = c.f77866k;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "An unexpected Exception occured while trying to instantiate a dynamic proxy.", e11);
            }
            throw new RuntimeException(e11);
        }
    }
}
