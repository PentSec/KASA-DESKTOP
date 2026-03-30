package com.google.common.math;

import com.google.common.base.l;

/* JADX INFO: compiled from: LinearTransformation.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: compiled from: LinearTransformation.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double f7873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final double f7874b;

        public d a(double slope) {
            l.d(!Double.isNaN(slope));
            return com.google.common.math.b.c(slope) ? new C0159d(slope, this.f7874b - (this.f7873a * slope)) : new e(this.f7873a);
        }

        private b(double x12, double y12) {
            this.f7873a = x12;
            this.f7874b = y12;
        }
    }

    /* JADX INFO: compiled from: LinearTransformation.java */
    private static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f7875a = new c();

        private c() {
        }

        public String toString() {
            return "NaN";
        }
    }

    /* JADX INFO: renamed from: com.google.common.math.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LinearTransformation.java */
    private static final class C0159d extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final double f7876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final double f7877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        d f7878c = null;

        C0159d(double slope, double yIntercept) {
            this.f7876a = slope;
            this.f7877b = yIntercept;
        }

        public String toString() {
            return String.format("y = %g * x + %g", Double.valueOf(this.f7876a), Double.valueOf(this.f7877b));
        }
    }

    /* JADX INFO: compiled from: LinearTransformation.java */
    private static final class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final double f7879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d f7880b = null;

        e(double x11) {
            this.f7879a = x11;
        }

        public String toString() {
            return String.format("x = %g", Double.valueOf(this.f7879a));
        }
    }

    public static d a() {
        return c.f7875a;
    }

    public static d b(double y11) {
        l.d(com.google.common.math.b.c(y11));
        return new C0159d(0.0d, y11);
    }

    public static b c(double x12, double y12) {
        l.d(com.google.common.math.b.c(x12) && com.google.common.math.b.c(y12));
        return new b(x12, y12);
    }

    public static d d(double x11) {
        l.d(com.google.common.math.b.c(x11));
        return new e(x11);
    }
}
