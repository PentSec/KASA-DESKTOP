package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.BinderThread;
import com.google.android.exoplayer2.video.spherical.b;

/* JADX INFO: compiled from: TouchTracker.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, b.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f6840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f6841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final GestureDetector f6842e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f6838a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f6839b = new PointF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile float f6843f = 3.1415927f;

    /* JADX INFO: compiled from: TouchTracker.java */
    public interface a {
        void b(PointF scrollOffsetDegrees);

        default boolean onSingleTapUp(MotionEvent event) {
            return false;
        }
    }

    public h(Context context, a listener, float pxPerDegrees) {
        this.f6840c = listener;
        this.f6841d = pxPerDegrees;
        this.f6842e = new GestureDetector(context, this);
    }

    @Override // com.google.android.exoplayer2.video.spherical.b.a
    @BinderThread
    public void a(float[] deviceOrientationMatrix, float roll) {
        this.f6843f = -roll;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e11) {
        this.f6838a.set(e11.getX(), e11.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        float x11 = (e22.getX() - this.f6838a.x) / this.f6841d;
        float y11 = e22.getY();
        PointF pointF = this.f6838a;
        float f11 = (y11 - pointF.y) / this.f6841d;
        pointF.set(e22.getX(), e22.getY());
        double d11 = this.f6843f;
        float fCos = (float) Math.cos(d11);
        float fSin = (float) Math.sin(d11);
        PointF pointF2 = this.f6839b;
        pointF2.x -= (fCos * x11) - (fSin * f11);
        float f12 = pointF2.y + (fSin * x11) + (fCos * f11);
        pointF2.y = f12;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f12));
        this.f6840c.b(this.f6839b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        return this.f6840c.onSingleTapUp(e11);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        return this.f6842e.onTouchEvent(event);
    }
}
