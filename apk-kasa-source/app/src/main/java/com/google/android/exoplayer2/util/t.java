package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* JADX INFO: compiled from: LongArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f6685b;

    public t() {
        this(32);
    }

    public void a(long value) {
        int i11 = this.f6684a;
        long[] jArr = this.f6685b;
        if (i11 == jArr.length) {
            this.f6685b = Arrays.copyOf(jArr, i11 * 2);
        }
        long[] jArr2 = this.f6685b;
        int i12 = this.f6684a;
        this.f6684a = i12 + 1;
        jArr2[i12] = value;
    }

    public long b(int index) {
        if (index >= 0 && index < this.f6684a) {
            return this.f6685b[index];
        }
        int i11 = this.f6684a;
        StringBuilder sb2 = new StringBuilder(46);
        sb2.append("Invalid index ");
        sb2.append(index);
        sb2.append(", size is ");
        sb2.append(i11);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public int c() {
        return this.f6684a;
    }

    public long[] d() {
        return Arrays.copyOf(this.f6685b, this.f6684a);
    }

    public t(int initialCapacity) {
        this.f6685b = new long[initialCapacity];
    }
}
