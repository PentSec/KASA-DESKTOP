package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import java.util.Arrays;

/* JADX INFO: compiled from: TimedValueQueue.java */
/* JADX INFO: loaded from: classes.dex */
public final class n0<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f6638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V[] f6639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6641d;

    public n0() {
        this(10);
    }

    private void b(long timestamp, V value) {
        int i11 = this.f6640c;
        int i12 = this.f6641d;
        V[] vArr = this.f6639b;
        int length = (i11 + i12) % vArr.length;
        this.f6638a[length] = timestamp;
        vArr[length] = value;
        this.f6641d = i12 + 1;
    }

    private void d(long timestamp) {
        if (this.f6641d > 0) {
            if (timestamp <= this.f6638a[((this.f6640c + r0) - 1) % this.f6639b.length]) {
                c();
            }
        }
    }

    private void e() {
        int length = this.f6639b.length;
        if (this.f6641d < length) {
            return;
        }
        int i11 = length * 2;
        long[] jArr = new long[i11];
        V[] vArr = (V[]) f(i11);
        int i12 = this.f6640c;
        int i13 = length - i12;
        System.arraycopy(this.f6638a, i12, jArr, 0, i13);
        System.arraycopy(this.f6639b, this.f6640c, vArr, 0, i13);
        int i14 = this.f6640c;
        if (i14 > 0) {
            System.arraycopy(this.f6638a, 0, jArr, i13, i14);
            System.arraycopy(this.f6639b, 0, vArr, i13, this.f6640c);
        }
        this.f6638a = jArr;
        this.f6639b = vArr;
        this.f6640c = 0;
    }

    private static <V> V[] f(int i11) {
        return (V[]) new Object[i11];
    }

    @Nullable
    private V h(long timestamp, boolean onlyOlder) {
        V vK = null;
        long j11 = LocationRequestCompat.PASSIVE_INTERVAL;
        while (this.f6641d > 0) {
            long j12 = timestamp - this.f6638a[this.f6640c];
            if (j12 < 0 && (onlyOlder || (-j12) >= j11)) {
                break;
            }
            vK = k();
            j11 = j12;
        }
        return vK;
    }

    @Nullable
    private V k() {
        a.g(this.f6641d > 0);
        V[] vArr = this.f6639b;
        int i11 = this.f6640c;
        V v11 = vArr[i11];
        vArr[i11] = null;
        this.f6640c = (i11 + 1) % vArr.length;
        this.f6641d--;
        return v11;
    }

    public synchronized void a(long timestamp, V value) {
        d(timestamp);
        e();
        b(timestamp, value);
    }

    public synchronized void c() {
        this.f6640c = 0;
        this.f6641d = 0;
        Arrays.fill(this.f6639b, (Object) null);
    }

    @Nullable
    public synchronized V g(long timestamp) {
        return h(timestamp, false);
    }

    @Nullable
    public synchronized V i() {
        return this.f6641d == 0 ? null : k();
    }

    @Nullable
    public synchronized V j(long timestamp) {
        return h(timestamp, true);
    }

    public synchronized int l() {
        return this.f6641d;
    }

    public n0(int i11) {
        this.f6638a = new long[i11];
        this.f6639b = (V[]) f(i11);
    }
}
