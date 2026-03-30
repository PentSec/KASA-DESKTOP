package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: compiled from: ObjectCountLinkedHashMap.java */
/* JADX INFO: loaded from: classes2.dex */
class n0<K> extends m0<K> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    transient long[] f7828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient int f7829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient int f7830k;

    n0(int expectedSize) {
        this(expectedSize, 1.0f);
    }

    private int E(int entry) {
        return (int) (this.f7828i[entry] >>> 32);
    }

    private int F(int entry) {
        return (int) this.f7828i[entry];
    }

    private void G(int entry, int pred) {
        long[] jArr = this.f7828i;
        jArr[entry] = (jArr[entry] & 4294967295L) | (((long) pred) << 32);
    }

    private void H(int pred, int succ) {
        if (pred == -2) {
            this.f7829j = succ;
        } else {
            I(pred, succ);
        }
        if (succ == -2) {
            this.f7830k = pred;
        } else {
            G(succ, pred);
        }
    }

    private void I(int entry, int succ) {
        long[] jArr = this.f7828i;
        jArr[entry] = (jArr[entry] & (-4294967296L)) | (((long) succ) & 4294967295L);
    }

    @Override // com.google.common.collect.m0
    public void a() {
        super.a();
        this.f7829j = -2;
        this.f7830k = -2;
    }

    @Override // com.google.common.collect.m0
    int e() {
        int i11 = this.f7829j;
        if (i11 == -2) {
            return -1;
        }
        return i11;
    }

    @Override // com.google.common.collect.m0
    void n(int expectedSize, float loadFactor) {
        super.n(expectedSize, loadFactor);
        this.f7829j = -2;
        this.f7830k = -2;
        long[] jArr = new long[expectedSize];
        this.f7828i = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // com.google.common.collect.m0
    void o(int entryIndex, K key, int value, int hash) {
        super.o(entryIndex, key, value, hash);
        H(this.f7830k, entryIndex);
        H(entryIndex, -2);
    }

    @Override // com.google.common.collect.m0
    void p(int dstIndex) {
        int iC = C() - 1;
        H(E(dstIndex), F(dstIndex));
        if (dstIndex < iC) {
            H(E(iC), dstIndex);
            H(dstIndex, F(iC));
        }
        super.p(dstIndex);
    }

    @Override // com.google.common.collect.m0
    int s(int index) {
        int iF = F(index);
        if (iF == -2) {
            return -1;
        }
        return iF;
    }

    @Override // com.google.common.collect.m0
    int t(int oldNextIndex, int removedIndex) {
        return oldNextIndex == C() ? removedIndex : oldNextIndex;
    }

    @Override // com.google.common.collect.m0
    void y(int newCapacity) {
        super.y(newCapacity);
        long[] jArr = this.f7828i;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, newCapacity);
        this.f7828i = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, newCapacity, -1L);
    }

    n0(int expectedSize, float loadFactor) {
        super(expectedSize, loadFactor);
    }
}
