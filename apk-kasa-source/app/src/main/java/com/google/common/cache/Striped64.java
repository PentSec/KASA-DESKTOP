package com.google.common.cache;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
abstract class Striped64 extends Number {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f7278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f7279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f7280c;
    volatile transient long base;
    volatile transient int busy;
    volatile transient b[] cells;
    static final ThreadLocal<int[]> threadHashCode = new ThreadLocal<>();
    static final Random rng = new Random();
    static final int NCPU = Runtime.getRuntime().availableProcessors();

    class a implements PrivilegedExceptionAction<Unsafe> {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }
    }

    static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Unsafe f7281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f7282c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile long f7283a;

        static {
            try {
                Unsafe unsafeA = Striped64.a();
                f7281b = unsafeA;
                f7282c = unsafeA.objectFieldOffset(b.class.getDeclaredField("a"));
            } catch (Exception e11) {
                throw new Error(e11);
            }
        }

        b(long x11) {
            this.f7283a = x11;
        }

        final boolean a(long cmp, long val) {
            return f7281b.compareAndSwapLong(this, f7282c, cmp, val);
        }
    }

    static {
        try {
            Unsafe unsafeA = a();
            f7278a = unsafeA;
            f7279b = unsafeA.objectFieldOffset(Striped64.class.getDeclaredField("base"));
            f7280c = unsafeA.objectFieldOffset(Striped64.class.getDeclaredField("busy"));
        } catch (Exception e11) {
            throw new Error(e11);
        }
    }

    Striped64() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Unsafe a() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                return (Unsafe) AccessController.doPrivileged(new a());
            }
        } catch (PrivilegedActionException e11) {
            throw new RuntimeException("Could not initialize intrinsics", e11.getCause());
        }
    }

    final boolean casBase(long cmp, long val) {
        return f7278a.compareAndSwapLong(this, f7279b, cmp, val);
    }

    final boolean casBusy() {
        return f7278a.compareAndSwapInt(this, f7280c, 0, 1);
    }

    abstract long fn(long currentValue, long newValue);

    final void internalReset(long initialValue) {
        b[] bVarArr = this.cells;
        this.base = initialValue;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                if (bVar != null) {
                    bVar.f7283a = initialValue;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ee A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void retryUpdate(long r17, int[] r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.Striped64.retryUpdate(long, int[], boolean):void");
    }
}
