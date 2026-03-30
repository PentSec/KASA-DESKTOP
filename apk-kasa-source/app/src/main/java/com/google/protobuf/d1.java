package com.google.protobuf;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: UnsafeUtil.java */
/* JADX INFO: loaded from: classes2.dex */
final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f9014a = Logger.getLogger(d1.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Unsafe f9015b = n();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f9016c = l();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f9017d = u();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f9018e = t();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f9019f = c(byte[].class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f9020g = c(boolean[].class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f9021h = d(boolean[].class);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f9022i = c(int[].class);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f9023j = d(int[].class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f9024k = c(long[].class);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f9025l = d(long[].class);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f9026m = c(float[].class);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f9027n = d(float[].class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f9028o = c(double[].class);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f9029p = d(double[].class);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f9030q = c(Object[].class);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f9031r = d(Object[].class);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f9032s = h(e());

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f9033t = h(s());

    /* JADX INFO: compiled from: UnsafeUtil.java */
    static class a implements PrivilegedExceptionAction<Unsafe> {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws Exception {
            for (java.lang.reflect.Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class b extends c {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.d1.c
        public void c(long j11, byte[] bArr, long j12, long j13) {
            this.f9034a.copyMemory((Object) null, j11, bArr, d1.f9019f + j12, j13);
        }

        @Override // com.google.protobuf.d1.c
        public byte d(long j11) {
            return this.f9034a.getByte(j11);
        }

        @Override // com.google.protobuf.d1.c
        public byte e(Object obj, long j11) {
            return this.f9034a.getByte(obj, j11);
        }

        @Override // com.google.protobuf.d1.c
        public long f(long j11) {
            return this.f9034a.getLong(j11);
        }

        @Override // com.google.protobuf.d1.c
        public void j(Object obj, long j11, byte b11) {
            this.f9034a.putByte(obj, j11, b11);
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f9034a;

        c(Unsafe unsafe) {
            this.f9034a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f9034a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f9034a.arrayIndexScale(cls);
        }

        public abstract void c(long j11, byte[] bArr, long j12, long j13);

        public abstract byte d(long j11);

        public abstract byte e(Object obj, long j11);

        public abstract long f(long j11);

        public final long g(Object obj, long j11) {
            return this.f9034a.getLong(obj, j11);
        }

        public final Object h(Object obj, long j11) {
            return this.f9034a.getObject(obj, j11);
        }

        public final long i(java.lang.reflect.Field field) {
            return this.f9034a.objectFieldOffset(field);
        }

        public abstract void j(Object obj, long j11, byte b11);
    }

    private d1() {
    }

    static long b(ByteBuffer byteBuffer) {
        return f9016c.g(byteBuffer, f9032s);
    }

    private static int c(Class<?> cls) {
        if (f9018e) {
            return f9016c.a(cls);
        }
        return -1;
    }

    private static int d(Class<?> cls) {
        if (f9018e) {
            return f9016c.b(cls);
        }
        return -1;
    }

    private static java.lang.reflect.Field e() {
        java.lang.reflect.Field fieldG = g(Buffer.class, "address");
        if (fieldG == null || fieldG.getType() != Long.TYPE) {
            return null;
        }
        return fieldG;
    }

    static void f(long j11, byte[] bArr, long j12, long j13) {
        f9016c.c(j11, bArr, j12, j13);
    }

    private static java.lang.reflect.Field g(Class<?> cls, String str) {
        try {
            java.lang.reflect.Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long h(java.lang.reflect.Field field) {
        c cVar;
        if (field == null || (cVar = f9016c) == null) {
            return -1L;
        }
        return cVar.i(field);
    }

    static byte i(long j11) {
        return f9016c.d(j11);
    }

    static byte j(byte[] bArr, long j11) {
        return f9016c.e(bArr, f9019f + j11);
    }

    static long k(long j11) {
        return f9016c.f(j11);
    }

    private static c l() {
        Unsafe unsafe = f9015b;
        if (unsafe == null) {
            return null;
        }
        return new b(unsafe);
    }

    static Object m(Object obj, long j11) {
        return f9016c.h(obj, j11);
    }

    static Unsafe n() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean o() {
        return f9018e;
    }

    static boolean p() {
        return f9017d;
    }

    static long q(java.lang.reflect.Field field) {
        return f9016c.i(field);
    }

    static void r(byte[] bArr, long j11, byte b11) {
        f9016c.j(bArr, f9019f + j11, b11);
    }

    private static java.lang.reflect.Field s() {
        java.lang.reflect.Field fieldG = g(String.class, "value");
        if (fieldG == null || fieldG.getType() != char[].class) {
            return null;
        }
        return fieldG;
    }

    private static boolean t() {
        Unsafe unsafe = f9015b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th2) {
            f9014a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
            return false;
        }
    }

    private static boolean u() {
        Unsafe unsafe = f9015b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (e() == null) {
                return false;
            }
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th2) {
            f9014a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
            return false;
        }
    }
}
