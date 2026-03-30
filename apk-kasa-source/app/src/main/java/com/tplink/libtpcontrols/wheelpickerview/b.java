package com.tplink.libtpcontrols.wheelpickerview;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: LoopViewGestureListener.java */
/* JADX INFO: loaded from: classes6.dex */
final class b extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final LoopView f69549a;

    b(LoopView loopView) {
        this.f69549a = loopView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        this.f69549a.g(f12);
        return true;
    }
}
