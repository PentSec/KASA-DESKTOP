package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.j0;
import java.util.Arrays;

/* JADX INFO: compiled from: ObjectCountHashMap.java */
/* JADX INFO: loaded from: classes2.dex */
class m0<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient Object[] f7817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f7818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient int f7819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient int f7820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int[] f7821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    transient long[] f7822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient float f7823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient int f7824h;

    /* JADX INFO: compiled from: ObjectCountHashMap.java */
    class a extends Multisets.b<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f7825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7826b;

        a(int i11) {
            this.f7825a = (K) m0.this.f7817a[i11];
            this.f7826b = i11;
        }

        void a() {
            int i11 = this.f7826b;
            if (i11 == -1 || i11 >= m0.this.C() || !com.google.common.base.i.a(this.f7825a, m0.this.f7817a[this.f7826b])) {
                this.f7826b = m0.this.m(this.f7825a);
            }
        }

        @Override // com.google.common.collect.j0.a
        public int getCount() {
            a();
            int i11 = this.f7826b;
            if (i11 == -1) {
                return 0;
            }
            return m0.this.f7818b[i11];
        }

        @Override // com.google.common.collect.j0.a
        public K getElement() {
            return this.f7825a;
        }
    }

    m0() {
        n(3, 1.0f);
    }

    private void A(int newCapacity) {
        if (this.f7821e.length >= 1073741824) {
            this.f7824h = Integer.MAX_VALUE;
            return;
        }
        int i11 = ((int) (newCapacity * this.f7823g)) + 1;
        int[] iArrR = r(newCapacity);
        long[] jArr = this.f7822f;
        int length = iArrR.length - 1;
        for (int i12 = 0; i12 < this.f7819c; i12++) {
            int iH = h(jArr[i12]);
            int i13 = iH & length;
            int i14 = iArrR[i13];
            iArrR[i13] = i12;
            jArr[i12] = (((long) iH) << 32) | (((long) i14) & 4294967295L);
        }
        this.f7824h = i11;
        this.f7821e = iArrR;
    }

    private static long D(long entry, int newNext) {
        return (entry & (-4294967296L)) | (4294967295L & ((long) newNext));
    }

    static <K> m0<K> b() {
        return new m0<>();
    }

    static <K> m0<K> c(int expectedSize) {
        return new m0<>(expectedSize);
    }

    private static int h(long entry) {
        return (int) (entry >>> 32);
    }

    private static int j(long entry) {
        return (int) entry;
    }

    private int l() {
        return this.f7821e.length - 1;
    }

    private static long[] q(int size) {
        long[] jArr = new long[size];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    private static int[] r(int size) {
        int[] iArr = new int[size];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private int w(Object key, int hash) {
        int iL = l() & hash;
        int i11 = this.f7821e[iL];
        if (i11 == -1) {
            return 0;
        }
        int i12 = -1;
        while (true) {
            if (h(this.f7822f[i11]) == hash && com.google.common.base.i.a(key, this.f7817a[i11])) {
                int i13 = this.f7818b[i11];
                if (i12 == -1) {
                    this.f7821e[iL] = j(this.f7822f[i11]);
                } else {
                    long[] jArr = this.f7822f;
                    jArr[i12] = D(jArr[i12], j(jArr[i11]));
                }
                p(i11);
                this.f7819c--;
                this.f7820d++;
                return i13;
            }
            int iJ = j(this.f7822f[i11]);
            if (iJ == -1) {
                return 0;
            }
            i12 = i11;
            i11 = iJ;
        }
    }

    private void z(int newSize) {
        int length = this.f7822f.length;
        if (newSize > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                y(iMax);
            }
        }
    }

    void B(int index, int newValue) {
        com.google.common.base.l.p(index, this.f7819c);
        this.f7818b[index] = newValue;
    }

    int C() {
        return this.f7819c;
    }

    public void a() {
        this.f7820d++;
        Arrays.fill(this.f7817a, 0, this.f7819c, (Object) null);
        Arrays.fill(this.f7818b, 0, this.f7819c, 0);
        Arrays.fill(this.f7821e, -1);
        Arrays.fill(this.f7822f, -1L);
        this.f7819c = 0;
    }

    void d(int minCapacity) {
        if (minCapacity > this.f7822f.length) {
            y(minCapacity);
        }
        if (minCapacity >= this.f7824h) {
            A(Math.max(2, Integer.highestOneBit(minCapacity - 1) << 1));
        }
    }

    int e() {
        return this.f7819c == 0 ? -1 : 0;
    }

    public int f(Object key) {
        int iM = m(key);
        if (iM == -1) {
            return 0;
        }
        return this.f7818b[iM];
    }

    j0.a<K> g(int index) {
        com.google.common.base.l.p(index, this.f7819c);
        return new a(index);
    }

    K i(int i11) {
        com.google.common.base.l.p(i11, this.f7819c);
        return (K) this.f7817a[i11];
    }

    int k(int index) {
        com.google.common.base.l.p(index, this.f7819c);
        return this.f7818b[index];
    }

    int m(Object key) {
        int iD = c0.d(key);
        int iJ = this.f7821e[l() & iD];
        while (iJ != -1) {
            long j11 = this.f7822f[iJ];
            if (h(j11) == iD && com.google.common.base.i.a(key, this.f7817a[iJ])) {
                return iJ;
            }
            iJ = j(j11);
        }
        return -1;
    }

    void n(int expectedSize, float loadFactor) {
        com.google.common.base.l.e(expectedSize >= 0, "Initial capacity must be non-negative");
        com.google.common.base.l.e(loadFactor > 0.0f, "Illegal load factor");
        int iA = c0.a(expectedSize, loadFactor);
        this.f7821e = r(iA);
        this.f7823g = loadFactor;
        this.f7817a = new Object[expectedSize];
        this.f7818b = new int[expectedSize];
        this.f7822f = q(expectedSize);
        this.f7824h = Math.max(1, (int) (iA * loadFactor));
    }

    void o(int entryIndex, K key, int value, int hash) {
        this.f7822f[entryIndex] = (((long) hash) << 32) | 4294967295L;
        this.f7817a[entryIndex] = key;
        this.f7818b[entryIndex] = value;
    }

    void p(int dstIndex) {
        int iC = C() - 1;
        if (dstIndex >= iC) {
            this.f7817a[dstIndex] = null;
            this.f7818b[dstIndex] = 0;
            this.f7822f[dstIndex] = -1;
            return;
        }
        Object[] objArr = this.f7817a;
        objArr[dstIndex] = objArr[iC];
        int[] iArr = this.f7818b;
        iArr[dstIndex] = iArr[iC];
        objArr[iC] = null;
        iArr[iC] = 0;
        long[] jArr = this.f7822f;
        long j11 = jArr[iC];
        jArr[dstIndex] = j11;
        jArr[iC] = -1;
        int iH = h(j11) & l();
        int[] iArr2 = this.f7821e;
        int i11 = iArr2[iH];
        if (i11 == iC) {
            iArr2[iH] = dstIndex;
            return;
        }
        while (true) {
            long j12 = this.f7822f[i11];
            int iJ = j(j12);
            if (iJ == iC) {
                this.f7822f[i11] = D(j12, dstIndex);
                return;
            }
            i11 = iJ;
        }
    }

    int s(int index) {
        int i11 = index + 1;
        if (i11 < this.f7819c) {
            return i11;
        }
        return -1;
    }

    int t(int oldNextIndex, int removedIndex) {
        return oldNextIndex - 1;
    }

    public int u(K key, int value) {
        l.d(value, "count");
        long[] jArr = this.f7822f;
        Object[] objArr = this.f7817a;
        int[] iArr = this.f7818b;
        int iD = c0.d(key);
        int iL = l() & iD;
        int i11 = this.f7819c;
        int[] iArr2 = this.f7821e;
        int i12 = iArr2[iL];
        if (i12 == -1) {
            iArr2[iL] = i11;
        } else {
            while (true) {
                long j11 = jArr[i12];
                if (h(j11) == iD && com.google.common.base.i.a(key, objArr[i12])) {
                    int i13 = iArr[i12];
                    iArr[i12] = value;
                    return i13;
                }
                int iJ = j(j11);
                if (iJ == -1) {
                    jArr[i12] = D(j11, i11);
                    break;
                }
                i12 = iJ;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i14 = i11 + 1;
        z(i14);
        o(i11, key, value, iD);
        this.f7819c = i14;
        if (i11 >= this.f7824h) {
            A(this.f7821e.length * 2);
        }
        this.f7820d++;
        return 0;
    }

    public int v(Object key) {
        return w(key, c0.d(key));
    }

    int x(int entryIndex) {
        return w(this.f7817a[entryIndex], h(this.f7822f[entryIndex]));
    }

    void y(int newCapacity) {
        this.f7817a = Arrays.copyOf(this.f7817a, newCapacity);
        this.f7818b = Arrays.copyOf(this.f7818b, newCapacity);
        long[] jArr = this.f7822f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, newCapacity);
        if (newCapacity > length) {
            Arrays.fill(jArrCopyOf, length, newCapacity, -1L);
        }
        this.f7822f = jArrCopyOf;
    }

    m0(m0<? extends K> map) {
        n(map.C(), 1.0f);
        int iE = map.e();
        while (iE != -1) {
            u(map.i(iE), map.k(iE));
            iE = map.s(iE);
        }
    }

    m0(int capacity) {
        this(capacity, 1.0f);
    }

    m0(int expectedSize, float loadFactor) {
        n(expectedSize, loadFactor);
    }
}
