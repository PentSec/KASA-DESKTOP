package com.google.protobuf;

/* JADX INFO: compiled from: ExtensionRegistryFactory.java */
/* JADX INFO: loaded from: classes2.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Class<?> f9132a = c();

    public static s a() {
        if (f9132a != null) {
            try {
                return b("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return s.f9139d;
    }

    private static final s b(String str) throws Exception {
        return (s) f9132a.getDeclaredMethod(str, new Class[0]).invoke(null, new Object[0]);
    }

    static Class<?> c() {
        try {
            int i11 = q.f9118j;
            return q.class;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
