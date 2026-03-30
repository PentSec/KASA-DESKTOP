package com.google.android.exoplayer2.source;

import android.util.SparseArray;

/* JADX INFO: compiled from: SpannedData.java */
/* JADX INFO: loaded from: classes.dex */
final class a0<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.g<V> f5280c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<V> f5279b = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5278a = -1;

    public a0(com.google.android.exoplayer2.util.g<V> removeCallback) {
        this.f5280c = removeCallback;
    }

    public void a(int i11, V v11) {
        if (this.f5278a == -1) {
            com.google.android.exoplayer2.util.a.g(this.f5279b.size() == 0);
            this.f5278a = 0;
        }
        if (this.f5279b.size() > 0) {
            SparseArray<V> sparseArray = this.f5279b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            com.google.android.exoplayer2.util.a.a(i11 >= iKeyAt);
            if (iKeyAt == i11) {
                com.google.android.exoplayer2.util.g<V> gVar = this.f5280c;
                SparseArray<V> sparseArray2 = this.f5279b;
                gVar.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f5279b.append(i11, v11);
    }

    public void b() {
        for (int i11 = 0; i11 < this.f5279b.size(); i11++) {
            this.f5280c.accept(this.f5279b.valueAt(i11));
        }
        this.f5278a = -1;
        this.f5279b.clear();
    }

    public void c(int i11) {
        for (int size = this.f5279b.size() - 1; size >= 0 && i11 < this.f5279b.keyAt(size); size--) {
            this.f5280c.accept(this.f5279b.valueAt(size));
            this.f5279b.removeAt(size);
        }
        this.f5278a = this.f5279b.size() > 0 ? Math.min(this.f5278a, this.f5279b.size() - 1) : -1;
    }

    public void d(int i11) {
        int i12 = 0;
        while (i12 < this.f5279b.size() - 1) {
            int i13 = i12 + 1;
            if (i11 < this.f5279b.keyAt(i13)) {
                return;
            }
            this.f5280c.accept(this.f5279b.valueAt(i12));
            this.f5279b.removeAt(i12);
            int i14 = this.f5278a;
            if (i14 > 0) {
                this.f5278a = i14 - 1;
            }
            i12 = i13;
        }
    }

    public V e(int key) {
        if (this.f5278a == -1) {
            this.f5278a = 0;
        }
        while (true) {
            int i11 = this.f5278a;
            if (i11 <= 0 || key >= this.f5279b.keyAt(i11)) {
                break;
            }
            this.f5278a--;
        }
        while (this.f5278a < this.f5279b.size() - 1 && key >= this.f5279b.keyAt(this.f5278a + 1)) {
            this.f5278a++;
        }
        return this.f5279b.valueAt(this.f5278a);
    }

    public V f() {
        return this.f5279b.valueAt(r0.size() - 1);
    }

    public boolean g() {
        return this.f5279b.size() == 0;
    }
}
