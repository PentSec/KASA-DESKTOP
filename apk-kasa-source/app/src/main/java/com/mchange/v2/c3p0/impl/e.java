package com.mchange.v2.c3p0.impl;

import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.io.IOException;
import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Collections;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: compiled from: C3P0ImplUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final i6.g f9878a = i6.d.e(e.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DbAuth f9879b = new DbAuth(null, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object[] f9880c = new Object[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Logger f9881d = new j6.a(i6.d.f("com.mchange.v2.c3p0"), null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f6.b f9882e = b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f9883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static String f9884g;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065  */
    static {
        /*
            java.lang.Class<com.mchange.v2.c3p0.impl.e> r0 = com.mchange.v2.c3p0.impl.e.class
            i6.g r0 = i6.d.e(r0)
            com.mchange.v2.c3p0.impl.e.f9878a = r0
            com.mchange.v2.c3p0.impl.DbAuth r0 = new com.mchange.v2.c3p0.impl.DbAuth
            r1 = 0
            r0.<init>(r1, r1)
            com.mchange.v2.c3p0.impl.e.f9879b = r0
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.mchange.v2.c3p0.impl.e.f9880c = r0
            j6.a r0 = new j6.a
            java.lang.String r2 = "com.mchange.v2.c3p0"
            i6.g r2 = i6.d.f(r2)
            r0.<init>(r2, r1)
            com.mchange.v2.c3p0.impl.e.f9881d = r0
            f6.b r0 = b()
            com.mchange.v2.c3p0.impl.e.f9882e = r0
            java.lang.String r0 = "com.mchange.v2.c3p0.VMID"
            java.lang.String r0 = b6.a.n(r0)
            if (r0 == 0) goto L65
            java.lang.String r0 = r0.trim()
            java.lang.String r2 = ""
            boolean r3 = r0.equals(r2)
            if (r3 != 0) goto L65
            java.lang.String r3 = "AUTO"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L45
            goto L65
        L45:
            java.lang.String r3 = "NONE"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L50
            com.mchange.v2.c3p0.impl.e.f9883f = r2
            goto L7a
        L50:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = "|"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.mchange.v2.c3p0.impl.e.f9883f = r0
            goto L7a
        L65:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = p6.a.f86315b
            r0.append(r2)
            r2 = 124(0x7c, float:1.74E-43)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.mchange.v2.c3p0.impl.e.f9883f = r0
        L7a:
            com.mchange.v2.c3p0.impl.e.f9884g = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mchange.v2.c3p0.impl.e.<clinit>():void");
    }

    private e() {
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.lang.Object r5) {
        /*
            if (r5 != 0) goto L4
            r5 = 0
            return r5
        L4:
            int r5 = java.lang.System.identityHashCode(r5)
            r0 = 16
            java.lang.String r5 = java.lang.Integer.toString(r5, r0)
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r1 = 128(0x80, float:1.8E-43)
            r0.<init>(r1)
            java.lang.String r1 = com.mchange.v2.c3p0.impl.e.f9883f
            r0.append(r1)
            f6.b r1 = com.mchange.v2.c3p0.impl.e.f9882e
            if (r1 == 0) goto L34
            long r1 = r1.a(r5)
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L34
            r0.append(r5)
            r5 = 35
            r0.append(r5)
            r0.append(r1)
            goto L37
        L34:
            r0.append(r5)
        L37:
            java.lang.String r5 = r0.toString()
            java.lang.String r5 = r5.intern()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mchange.v2.c3p0.impl.e.a(java.lang.Object):java.lang.String");
    }

    private static f6.b b() {
        return f6.c.b(f6.c.a(w5.f.f92012a));
    }

    public static String c(Map map) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("HexAsciiSerializedMap");
        stringBuffer.append('[');
        stringBuffer.append(com.mchange.lang.a.d(m6.c.d(map)));
        stringBuffer.append(']');
        return stringBuffer.toString();
    }

    public static DbAuth d(Object obj) throws SQLException {
        Method readMethod;
        if (obj == null) {
            return f9879b;
        }
        try {
            String str = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            for (PropertyDescriptor propertyDescriptor : Introspector.getBeanInfo(obj.getClass()).getPropertyDescriptors()) {
                Class propertyType = propertyDescriptor.getPropertyType();
                String name = propertyDescriptor.getName();
                if (propertyType == String.class && (readMethod = propertyDescriptor.getReadMethod()) != null) {
                    String str5 = (String) readMethod.invoke(obj, f9880c);
                    if ("user".equals(name)) {
                        str4 = str5;
                    } else if ("password".equals(name)) {
                        str3 = str5;
                    } else if ("overrideDefaultUser".equals(name)) {
                        str = str5;
                    } else if ("overrideDefaultPassword".equals(name)) {
                        str2 = str5;
                    }
                }
            }
            return str != null ? new DbAuth(str, str2) : str4 != null ? new DbAuth(str4, str3) : f9879b;
        } catch (Exception e11) {
            i6.g gVar = f9878a;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "An exception occurred while trying to extract the default authentification info from a bean.", e11);
            }
            throw n6.a.d(e11);
        }
    }

    public static Map e(String str) throws IOException, ClassNotFoundException {
        return str != null ? Collections.unmodifiableMap((Map) m6.c.b(com.mchange.lang.a.b(str.substring(22, str.length() - 1)))) : Collections.EMPTY_MAP;
    }

    static void f(Connection connection, boolean z11, boolean z12, boolean z13) throws SQLException {
        if (z11 || connection.getAutoCommit()) {
            return;
        }
        if (!z12 && !z13) {
            connection.rollback();
        }
        connection.setAutoCommit(true);
    }

    public static boolean g(Object obj, String str, Class[] clsArr) {
        try {
            return obj.getClass().getMethod(str, clsArr) != null;
        } catch (NoSuchMethodException unused) {
            return false;
        } catch (SecurityException e11) {
            i6.g gVar = f9878a;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "We were denied access in a check of whether " + obj + " supports method " + str + ". Prob means external clients have no access, returning false.", e11);
            }
            return false;
        }
    }
}
