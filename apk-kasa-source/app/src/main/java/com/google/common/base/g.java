package com.google.common.base;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MoreObjects.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: compiled from: MoreObjects.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0148b f7139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0148b f7140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7141d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f7142e;

        /* JADX INFO: compiled from: MoreObjects.java */
        private static final class a extends C0148b {
            private a() {
                super();
            }
        }

        /* JADX INFO: renamed from: com.google.common.base.g$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MoreObjects.java */
        private static class C0148b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f7143a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f7144b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            C0148b f7145c;

            private C0148b() {
            }
        }

        private C0148b e() {
            C0148b c0148b = new C0148b();
            this.f7140c.f7145c = c0148b;
            this.f7140c = c0148b;
            return c0148b;
        }

        private b f(Object value) {
            e().f7144b = value;
            return this;
        }

        private b g(String name, Object value) {
            C0148b c0148bE = e();
            c0148bE.f7144b = value;
            c0148bE.f7143a = (String) l.r(name);
            return this;
        }

        private a h() {
            a aVar = new a();
            this.f7140c.f7145c = aVar;
            this.f7140c = aVar;
            return aVar;
        }

        private b i(String name, Object value) {
            a aVarH = h();
            aVarH.f7144b = value;
            aVarH.f7143a = (String) l.r(name);
            return this;
        }

        private static boolean k(Object value) {
            return value instanceof CharSequence ? ((CharSequence) value).length() == 0 : value instanceof Collection ? ((Collection) value).isEmpty() : value instanceof Map ? ((Map) value).isEmpty() : value instanceof Optional ? !((Optional) value).isPresent() : value.getClass().isArray() && Array.getLength(value) == 0;
        }

        public b a(String name, double value) {
            return i(name, String.valueOf(value));
        }

        public b b(String name, int value) {
            return i(name, String.valueOf(value));
        }

        public b c(String name, long value) {
            return i(name, String.valueOf(value));
        }

        public b d(String name, Object value) {
            return g(name, value);
        }

        public b j(Object value) {
            return f(value);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String toString() {
            /*
                r8 = this;
                boolean r0 = r8.f7141d
                boolean r1 = r8.f7142e
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r3 = 32
                r2.<init>(r3)
                java.lang.String r3 = r8.f7138a
                r2.append(r3)
                r3 = 123(0x7b, float:1.72E-43)
                r2.append(r3)
                com.google.common.base.g$b$b r3 = r8.f7139b
                com.google.common.base.g$b$b r3 = r3.f7145c
                java.lang.String r4 = ""
            L1b:
                if (r3 == 0) goto L66
                java.lang.Object r5 = r3.f7144b
                boolean r6 = r3 instanceof com.google.common.base.g.b.a
                if (r6 != 0) goto L30
                if (r5 != 0) goto L28
                if (r0 != 0) goto L63
                goto L30
            L28:
                if (r1 == 0) goto L30
                boolean r6 = k(r5)
                if (r6 != 0) goto L63
            L30:
                r2.append(r4)
                java.lang.String r4 = r3.f7143a
                if (r4 == 0) goto L3f
                r2.append(r4)
                r4 = 61
                r2.append(r4)
            L3f:
                if (r5 == 0) goto L5e
                java.lang.Class r4 = r5.getClass()
                boolean r4 = r4.isArray()
                if (r4 == 0) goto L5e
                r4 = 1
                java.lang.Object[] r6 = new java.lang.Object[r4]
                r7 = 0
                r6[r7] = r5
                java.lang.String r5 = java.util.Arrays.deepToString(r6)
                int r6 = r5.length()
                int r6 = r6 - r4
                r2.append(r5, r4, r6)
                goto L61
            L5e:
                r2.append(r5)
            L61:
                java.lang.String r4 = ", "
            L63:
                com.google.common.base.g$b$b r3 = r3.f7145c
                goto L1b
            L66:
                r0 = 125(0x7d, float:1.75E-43)
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.base.g.b.toString():java.lang.String");
        }

        private b(String className) {
            C0148b c0148b = new C0148b();
            this.f7139b = c0148b;
            this.f7140c = c0148b;
            this.f7141d = false;
            this.f7142e = false;
            this.f7138a = (String) l.r(className);
        }
    }

    public static <T> T a(T first, T second) {
        if (first != null) {
            return first;
        }
        if (second != null) {
            return second;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b b(Object self) {
        return new b(self.getClass().getSimpleName());
    }
}
