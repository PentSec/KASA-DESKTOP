package com.google.android.exoplayer2.util;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: IntArrayQueue.java */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6642a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6643b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6644c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f6645d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6646e;

    public o() {
        this.f6646e = r0.length - 1;
    }

    private void c() {
        int[] iArr = this.f6645d;
        int length = iArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i11 = this.f6642a;
        int i12 = length2 - i11;
        System.arraycopy(iArr, i11, iArr2, 0, i12);
        System.arraycopy(this.f6645d, 0, iArr2, i12, i11);
        this.f6642a = 0;
        this.f6643b = this.f6644c - 1;
        this.f6645d = iArr2;
        this.f6646e = iArr2.length - 1;
    }

    public void a(int value) {
        if (this.f6644c == this.f6645d.length) {
            c();
        }
        int i11 = (this.f6643b + 1) & this.f6646e;
        this.f6643b = i11;
        this.f6645d[i11] = value;
        this.f6644c++;
    }

    public void b() {
        this.f6642a = 0;
        this.f6643b = -1;
        this.f6644c = 0;
    }

    public boolean d() {
        return this.f6644c == 0;
    }

    public int e() {
        int i11 = this.f6644c;
        if (i11 == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f6645d;
        int i12 = this.f6642a;
        int i13 = iArr[i12];
        this.f6642a = (i12 + 1) & this.f6646e;
        this.f6644c = i11 - 1;
        return i13;
    }
}
