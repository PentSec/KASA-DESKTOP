package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FlexLine.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f7070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f7071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f7072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f7073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f7074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f7075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f7076k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f7077l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f7078m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f7080o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f7081p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f7066a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7067b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7068c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f7069d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    List<Integer> f7079n = new ArrayList();

    b() {
    }

    public int a() {
        return this.f7072g;
    }

    public int b() {
        return this.f7073h;
    }

    public int c() {
        return this.f7073h - this.f7074i;
    }

    void d(View view, int i11, int i12, int i13, int i14) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f7066a = Math.min(this.f7066a, (view.getLeft() - flexItem.T()) - i11);
        this.f7067b = Math.min(this.f7067b, (view.getTop() - flexItem.k()) - i12);
        this.f7068c = Math.max(this.f7068c, view.getRight() + flexItem.U() + i13);
        this.f7069d = Math.max(this.f7069d, view.getBottom() + flexItem.r() + i14);
    }
}
