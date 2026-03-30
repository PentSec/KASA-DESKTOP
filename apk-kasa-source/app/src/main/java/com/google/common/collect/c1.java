package com.google.common.collect;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: TopKSelector.java */
/* JADX INFO: loaded from: classes2.dex */
final class c1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Comparator<? super T> f7794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T[] f7795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private T f7797e;

    private c1(Comparator<? super T> comparator, int i11) {
        this.f7794b = (Comparator) com.google.common.base.l.s(comparator, "comparator");
        this.f7793a = i11;
        com.google.common.base.l.f(i11 >= 0, "k (%s) must be >= 0", i11);
        com.google.common.base.l.f(i11 <= 1073741823, "k (%s) must be <= Integer.MAX_VALUE / 2", i11);
        this.f7795c = (T[]) new Object[com.google.common.math.c.b(i11, 2)];
        this.f7796d = 0;
        this.f7797e = null;
    }

    public static <T> c1<T> a(int k11, Comparator<? super T> comparator) {
        return new c1<>(comparator, k11);
    }

    private int d(int i11, int i12, int i13) {
        Object objA = k0.a(this.f7795c[i13]);
        T[] tArr = this.f7795c;
        tArr[i13] = tArr[i12];
        int i14 = i11;
        while (i11 < i12) {
            if (this.f7794b.compare((Object) k0.a(this.f7795c[i11]), objA) < 0) {
                e(i14, i11);
                i14++;
            }
            i11++;
        }
        T[] tArr2 = this.f7795c;
        tArr2[i12] = tArr2[i14];
        tArr2[i14] = objA;
        return i14;
    }

    private void e(int i11, int j11) {
        T[] tArr = this.f7795c;
        T t11 = tArr[i11];
        tArr[i11] = tArr[j11];
        tArr[j11] = t11;
    }

    private void g() {
        int i11 = (this.f7793a * 2) - 1;
        int iE = com.google.common.math.c.e(i11 + 0, RoundingMode.CEILING) * 3;
        int iMax = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (iMax >= i11) {
                break;
            }
            int iD = d(iMax, i11, ((iMax + i11) + 1) >>> 1);
            int i14 = this.f7793a;
            if (iD <= i14) {
                if (iD >= i14) {
                    break;
                }
                iMax = Math.max(iD, iMax + 1);
                i13 = iD;
            } else {
                i11 = iD - 1;
            }
            i12++;
            if (i12 >= iE) {
                Arrays.sort(this.f7795c, iMax, i11 + 1, this.f7794b);
                break;
            }
        }
        this.f7796d = this.f7793a;
        this.f7797e = (T) k0.a(this.f7795c[i13]);
        while (true) {
            i13++;
            if (i13 >= this.f7793a) {
                return;
            }
            if (this.f7794b.compare((Object) k0.a(this.f7795c[i13]), (Object) k0.a(this.f7797e)) > 0) {
                this.f7797e = this.f7795c[i13];
            }
        }
    }

    public void b(T t11) {
        int i11 = this.f7793a;
        if (i11 == 0) {
            return;
        }
        int i12 = this.f7796d;
        if (i12 == 0) {
            this.f7795c[0] = t11;
            this.f7797e = t11;
            this.f7796d = 1;
            return;
        }
        if (i12 < i11) {
            T[] tArr = this.f7795c;
            this.f7796d = i12 + 1;
            tArr[i12] = t11;
            if (this.f7794b.compare(t11, (Object) k0.a(this.f7797e)) > 0) {
                this.f7797e = t11;
                return;
            }
            return;
        }
        if (this.f7794b.compare(t11, (Object) k0.a(this.f7797e)) < 0) {
            T[] tArr2 = this.f7795c;
            int i13 = this.f7796d;
            int i14 = i13 + 1;
            this.f7796d = i14;
            tArr2[i13] = t11;
            if (i14 == this.f7793a * 2) {
                g();
            }
        }
    }

    public void c(Iterator<? extends T> elements) {
        while (elements.hasNext()) {
            b(elements.next());
        }
    }

    public List<T> f() {
        T[] tArr = this.f7795c;
        Arrays.sort(tArr, 0, this.f7796d, this.f7794b);
        int i11 = this.f7796d;
        int i12 = this.f7793a;
        if (i11 > i12) {
            T[] tArr2 = this.f7795c;
            Arrays.fill(tArr2, i12, tArr2.length, (Object) null);
            int i13 = this.f7793a;
            this.f7796d = i13;
            this.f7797e = this.f7795c[i13 - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(tArr, this.f7796d)));
    }
}
