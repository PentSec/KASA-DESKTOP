package com.tplink.libtpcontrols.wheelpicker.core;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import m60.b;

/* JADX INFO: compiled from: OverScrollerCompat.java */
/* JADX INFO: loaded from: classes6.dex */
@TargetApi(9)
class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OverScroller f69454a;

    a(Context context, Interpolator interpolator) {
        this.f69454a = new OverScroller(context, interpolator);
    }

    @Override // m60.b
    public void a(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21) {
        this.f69454a.fling(i11, i12, i13, i14, i15, i16, i17, i18, i19, i21);
    }

    @Override // m60.b
    public void b(int i11, int i12, int i13, int i14, int i15) {
        this.f69454a.startScroll(i11, i12, i13, i14, i15);
    }

    @Override // m60.b
    @TargetApi(11)
    public void c(float f11) {
        this.f69454a.setFriction(f11);
    }

    @Override // m60.b
    public void d() {
        this.f69454a.abortAnimation();
    }

    @Override // m60.b
    public int e() {
        return this.f69454a.getCurrX();
    }

    @Override // m60.b
    public int f() {
        return this.f69454a.getCurrY();
    }

    @Override // m60.b
    public boolean g() {
        return this.f69454a.computeScrollOffset();
    }

    @Override // m60.b
    public boolean isFinished() {
        return this.f69454a.isFinished();
    }
}
