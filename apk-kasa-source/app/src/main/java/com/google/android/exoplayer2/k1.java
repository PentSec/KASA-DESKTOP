package com.google.android.exoplayer2;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: PlaylistTimeline.java */
/* JADX INFO: loaded from: classes.dex */
final class k1 extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f4718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f4719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final u1[] f4720j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object[] f4721k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final HashMap<Object, Integer> f4722l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(Collection<? extends d1> mediaSourceInfoHolders, com.google.android.exoplayer2.source.x shuffleOrder) {
        super(false, shuffleOrder);
        int iP = 0;
        int size = mediaSourceInfoHolders.size();
        this.f4718h = new int[size];
        this.f4719i = new int[size];
        this.f4720j = new u1[size];
        this.f4721k = new Object[size];
        this.f4722l = new HashMap<>();
        int i11 = 0;
        int i12 = 0;
        for (d1 d1Var : mediaSourceInfoHolders) {
            this.f4720j[i12] = d1Var.a();
            this.f4719i[i12] = iP;
            this.f4718h[i12] = i11;
            iP += this.f4720j[i12].p();
            i11 += this.f4720j[i12].i();
            this.f4721k[i12] = d1Var.getUid();
            this.f4722l.put(this.f4721k[i12], Integer.valueOf(i12));
            i12++;
        }
        this.f4716f = iP;
        this.f4717g = i11;
    }

    @Override // com.google.android.exoplayer2.a
    protected int A(int childIndex) {
        return this.f4719i[childIndex];
    }

    @Override // com.google.android.exoplayer2.a
    protected u1 D(int childIndex) {
        return this.f4720j[childIndex];
    }

    List<u1> E() {
        return Arrays.asList(this.f4720j);
    }

    @Override // com.google.android.exoplayer2.u1
    public int i() {
        return this.f4717g;
    }

    @Override // com.google.android.exoplayer2.u1
    public int p() {
        return this.f4716f;
    }

    @Override // com.google.android.exoplayer2.a
    protected int s(Object childUid) {
        Integer num = this.f4722l.get(childUid);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.exoplayer2.a
    protected int t(int periodIndex) {
        return com.google.android.exoplayer2.util.s0.h(this.f4718h, periodIndex + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.a
    protected int u(int windowIndex) {
        return com.google.android.exoplayer2.util.s0.h(this.f4719i, windowIndex + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.a
    protected Object x(int childIndex) {
        return this.f4721k[childIndex];
    }

    @Override // com.google.android.exoplayer2.a
    protected int z(int childIndex) {
        return this.f4718h[childIndex];
    }
}
