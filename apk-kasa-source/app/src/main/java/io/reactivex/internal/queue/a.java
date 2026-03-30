package io.reactivex.internal.queue;

import gf0.h;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: SpscLinkedArrayQueue.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a<T> implements h<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f79375k = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f79376o = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f79378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f79379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f79380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    AtomicReferenceArray<Object> f79381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f79382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    AtomicReferenceArray<Object> f79383g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicLong f79377a = new AtomicLong();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final AtomicLong f79384i = new AtomicLong();

    public a(int i11) {
        int iA = io.reactivex.internal.util.h.a(Math.max(8, i11));
        int i12 = iA - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iA + 1);
        this.f79381e = atomicReferenceArray;
        this.f79380d = i12;
        a(iA);
        this.f79383g = atomicReferenceArray;
        this.f79382f = i12;
        this.f79379c = i12 - 1;
        o(0L);
    }

    private void a(int i11) {
        this.f79378b = Math.min(i11 / 4, f79375k);
    }

    private static int c(long j11, int i11) {
        return b(((int) j11) & i11);
    }

    private long d() {
        return this.f79384i.get();
    }

    private long e() {
        return this.f79377a.get();
    }

    private long f() {
        return this.f79384i.get();
    }

    private static <E> Object g(AtomicReferenceArray<Object> atomicReferenceArray, int i11) {
        return atomicReferenceArray.get(i11);
    }

    private AtomicReferenceArray<Object> h(AtomicReferenceArray<Object> atomicReferenceArray, int i11) {
        int iB = b(i11);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) g(atomicReferenceArray, iB);
        m(atomicReferenceArray, iB, null);
        return atomicReferenceArray2;
    }

    private long i() {
        return this.f79377a.get();
    }

    private T j(AtomicReferenceArray<Object> atomicReferenceArray, long j11, int i11) {
        this.f79383g = atomicReferenceArray;
        int iC = c(j11, i11);
        T t11 = (T) g(atomicReferenceArray, iC);
        if (t11 != null) {
            m(atomicReferenceArray, iC, null);
            l(j11 + 1);
        }
        return t11;
    }

    private void k(AtomicReferenceArray<Object> atomicReferenceArray, long j11, int i11, T t11, long j12) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f79381e = atomicReferenceArray2;
        this.f79379c = (j12 + j11) - 1;
        m(atomicReferenceArray2, i11, t11);
        n(atomicReferenceArray, atomicReferenceArray2);
        m(atomicReferenceArray, i11, f79376o);
        o(j11 + 1);
    }

    private void l(long j11) {
        this.f79384i.lazySet(j11);
    }

    private static void m(AtomicReferenceArray<Object> atomicReferenceArray, int i11, Object obj) {
        atomicReferenceArray.lazySet(i11, obj);
    }

    private void n(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m(atomicReferenceArray, b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    private void o(long j11) {
        this.f79377a.lazySet(j11);
    }

    private boolean p(AtomicReferenceArray<Object> atomicReferenceArray, T t11, long j11, int i11) {
        m(atomicReferenceArray, i11, t11);
        o(j11 + 1);
        return true;
    }

    @Override // gf0.i
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // gf0.i
    public boolean isEmpty() {
        return i() == f();
    }

    @Override // gf0.i
    public boolean offer(T t11) {
        if (t11 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.f79381e;
        long jE = e();
        int i11 = this.f79380d;
        int iC = c(jE, i11);
        if (jE < this.f79379c) {
            return p(atomicReferenceArray, t11, jE, iC);
        }
        long j11 = ((long) this.f79378b) + jE;
        if (g(atomicReferenceArray, c(j11, i11)) == null) {
            this.f79379c = j11 - 1;
            return p(atomicReferenceArray, t11, jE, iC);
        }
        if (g(atomicReferenceArray, c(1 + jE, i11)) == null) {
            return p(atomicReferenceArray, t11, jE, iC);
        }
        k(atomicReferenceArray, jE, iC, t11, i11);
        return true;
    }

    @Override // gf0.h, gf0.i
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f79383g;
        long jD = d();
        int i11 = this.f79382f;
        int iC = c(jD, i11);
        T t11 = (T) g(atomicReferenceArray, iC);
        boolean z11 = t11 == f79376o;
        if (t11 == null || z11) {
            if (z11) {
                return j(h(atomicReferenceArray, i11 + 1), jD, i11);
            }
            return null;
        }
        m(atomicReferenceArray, iC, null);
        l(jD + 1);
        return t11;
    }

    private static int b(int i11) {
        return i11;
    }
}
