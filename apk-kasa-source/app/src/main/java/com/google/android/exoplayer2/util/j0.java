package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.j0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: SlidingPercentile.java */
/* JADX INFO: loaded from: classes.dex */
public class j0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<b> f6614h = new Comparator() { // from class: com.google.android.exoplayer2.util.h0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return j0.g((j0.b) obj, (j0.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator<b> f6615i = new Comparator() { // from class: com.google.android.exoplayer2.util.i0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return j0.h((j0.b) obj, (j0.b) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6616a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6622g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f6618c = new b[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<b> f6617b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6619d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SlidingPercentile.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6624b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f6625c;

        private b() {
        }
    }

    public j0(int maxWeight) {
        this.f6616a = maxWeight;
    }

    private void d() {
        if (this.f6619d != 1) {
            Collections.sort(this.f6617b, f6614h);
            this.f6619d = 1;
        }
    }

    private void e() {
        if (this.f6619d != 0) {
            Collections.sort(this.f6617b, f6615i);
            this.f6619d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int g(b bVar, b bVar2) {
        return bVar.f6623a - bVar2.f6623a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int h(b bVar, b bVar2) {
        return Float.compare(bVar.f6625c, bVar2.f6625c);
    }

    public void c(int weight, float value) {
        b bVar;
        d();
        int i11 = this.f6622g;
        if (i11 > 0) {
            b[] bVarArr = this.f6618c;
            int i12 = i11 - 1;
            this.f6622g = i12;
            bVar = bVarArr[i12];
        } else {
            bVar = new b();
        }
        int i13 = this.f6620e;
        this.f6620e = i13 + 1;
        bVar.f6623a = i13;
        bVar.f6624b = weight;
        bVar.f6625c = value;
        this.f6617b.add(bVar);
        this.f6621f += weight;
        while (true) {
            int i14 = this.f6621f;
            int i15 = this.f6616a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            b bVar2 = this.f6617b.get(0);
            int i17 = bVar2.f6624b;
            if (i17 <= i16) {
                this.f6621f -= i17;
                this.f6617b.remove(0);
                int i18 = this.f6622g;
                if (i18 < 5) {
                    b[] bVarArr2 = this.f6618c;
                    this.f6622g = i18 + 1;
                    bVarArr2[i18] = bVar2;
                }
            } else {
                bVar2.f6624b = i17 - i16;
                this.f6621f -= i16;
            }
        }
    }

    public float f(float percentile) {
        e();
        float f11 = percentile * this.f6621f;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f6617b.size(); i12++) {
            b bVar = this.f6617b.get(i12);
            i11 += bVar.f6624b;
            if (i11 >= f11) {
                return bVar.f6625c;
            }
        }
        if (this.f6617b.isEmpty()) {
            return Float.NaN;
        }
        return this.f6617b.get(r5.size() - 1).f6625c;
    }

    public void i() {
        this.f6617b.clear();
        this.f6619d = -1;
        this.f6620e = 0;
        this.f6621f = 0;
    }
}
