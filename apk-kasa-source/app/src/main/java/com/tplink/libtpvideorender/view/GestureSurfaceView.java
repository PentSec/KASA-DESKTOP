package com.tplink.libtpvideorender.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import oc0.c;
import pc0.a;

/* JADX INFO: loaded from: classes6.dex */
public class GestureSurfaceView extends GLSurfaceViewGPU implements View.OnTouchListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f71391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f71392g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f71393i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f71394k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private GestureDetector f71395o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ScaleGestureDetector f71396p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f71397q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f71398r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f71399s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f71400v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f71401w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f71402x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f71403y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Context f71404z;

    public GestureSurfaceView(Context context) {
        super(context);
        this.f71391f = 4.0f;
        this.f71392g = 1.0f;
        this.f71393i = 1.0f;
        this.f71394k = false;
        this.f71398r = 0.0f;
        this.f71399s = 0.0f;
        this.f71400v = 0.0f;
        this.f71401w = 0.0f;
        this.f71402x = false;
        this.f71403y = false;
        this.f71404z = context;
    }

    private void b(MotionEvent e11) {
        j((getWidth() / 2.0f) * this.f71393i, (getHeight() / 2.0f) * this.f71393i, e11.getX() * this.f71393i, e11.getY() * this.f71393i);
    }

    private void c(Context context) {
        setOnTouchListener(this);
        setClickable(true);
        GestureDetector gestureDetector = new GestureDetector(context, this);
        this.f71395o = gestureDetector;
        gestureDetector.setOnDoubleTapListener(this);
        this.f71396p = new ScaleGestureDetector(context, this);
    }

    private void g() {
        c cVar = this.f71397q;
        if (cVar != null) {
            cVar.onVisionScaleChanged(this.f71393i);
        }
    }

    private float getHeightRange() {
        return this.f71387b.c();
    }

    private float getWidthRange() {
        return this.f71387b.f();
    }

    private void j(float endX, float endY, float startX, float startY) {
        float f11 = endX - startX;
        if (Math.abs(f11) < 10.0f) {
            f11 = 0.0f;
        }
        float f12 = endY - startY;
        if (Math.abs(f12) < 10.0f) {
            f12 = 0.0f;
        }
        this.f71398r = ((f11 * 2.0f) / getWidth()) * this.f71387b.g();
        this.f71399s = ((f12 * 2.0f) / getHeight()) * this.f71387b.d();
        float heightRange = getHeightRange();
        float widthRange = getWidthRange();
        float f13 = this.f71400v + this.f71398r;
        float f14 = this.f71401w - this.f71399s;
        if (Math.abs(f13) > widthRange) {
            if (f13 <= 0.0f) {
                widthRange = -widthRange;
            }
            this.f71398r = widthRange - this.f71400v;
            f13 = widthRange;
        }
        if (Math.abs(f14) > heightRange) {
            if (f14 <= 0.0f) {
                heightRange = -heightRange;
            }
            this.f71399s = this.f71401w - heightRange;
            f14 = heightRange;
        }
        a aVar = this.f71387b;
        if (aVar != null) {
            aVar.p(f13, f14);
            requestRender();
        }
    }

    @Override // com.tplink.libtpvideorender.view.GLSurfaceViewGPU
    public void a() {
        super.a();
        c(this.f71404z);
    }

    public boolean d() {
        float widthRange = getWidthRange();
        float f11 = this.f71400v;
        return f11 >= 0.0f && ((double) Math.abs(f11 - widthRange)) < 0.001d;
    }

    public boolean e() {
        float widthRange = getWidthRange();
        float f11 = this.f71400v;
        return f11 <= 0.0f && ((double) Math.abs((-f11) - widthRange)) < 0.001d;
    }

    protected boolean f() {
        return this.f71393i > this.f71392g;
    }

    public void i() {
        this.f71393i = this.f71392g;
        this.f71400v = 0.0f;
        this.f71401w = 0.0f;
        a aVar = this.f71387b;
        if (aVar != null) {
            aVar.h();
            requestRender();
        }
        g();
    }

    public void k(int width, int height) {
        this.f71391f = Math.max(height / 120.0f, 3.0f);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e11) {
        if (f()) {
            this.f71393i = this.f71392g;
            this.f71400v = 0.0f;
            this.f71401w = 0.0f;
            this.f71387b.h();
            requestRender();
        } else {
            float f11 = this.f71391f;
            this.f71393i = f11;
            this.f71400v = 0.0f;
            this.f71401w = 0.0f;
            this.f71387b.j(f11);
            b(e11);
        }
        g();
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent e11) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e11) {
        this.f71394k = false;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e11) {
        getParent().requestDisallowInterceptTouchEvent(false);
        performLongClick();
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector detector) {
        float scaleFactor = detector.getScaleFactor();
        float f11 = this.f71393i * scaleFactor;
        this.f71393i = f11;
        float f12 = this.f71391f;
        if (f11 > f12) {
            this.f71393i = f12;
        }
        float f13 = this.f71393i;
        float f14 = this.f71392g;
        if (f13 < f14) {
            this.f71393i = f14;
        }
        this.f71400v *= scaleFactor;
        this.f71401w *= scaleFactor;
        float heightRange = getHeightRange();
        float widthRange = getWidthRange();
        if (Math.abs(this.f71400v) > widthRange) {
            if (this.f71400v <= 0.0f) {
                widthRange = -widthRange;
            }
            this.f71400v = widthRange;
        }
        if (Math.abs(this.f71401w) > heightRange) {
            if (this.f71401w <= 0.0f) {
                heightRange = -heightRange;
            }
            this.f71401w = heightRange;
        }
        a aVar = this.f71387b;
        if (aVar != null) {
            aVar.j(this.f71393i);
            this.f71387b.p(this.f71400v, this.f71401w);
            requestRender();
        }
        g();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector detector) {
        this.f71394k = true;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent currentDownEvent, MotionEvent moveEvent, float distanceX, float distanceY) {
        int historySize;
        if ((this.f71393i == 1.0f && (distanceX > 20.0f || distanceX < -20.0f)) || ((distanceX > 20.0f && e()) || (distanceX < -20.0f && d()))) {
            boolean z11 = true;
            if (moveEvent.getPointerCount() == 2 && (historySize = moveEvent.getHistorySize() - 1) >= 0) {
                if (Math.abs(moveEvent.getX(0) - moveEvent.getX(1)) > Math.abs(moveEvent.getHistoricalX(0, historySize) - moveEvent.getHistoricalX(1, historySize))) {
                    z11 = false;
                }
            }
            if (z11) {
                getParent().requestDisallowInterceptTouchEvent(false);
                this.f71402x = false;
            }
        }
        if (!f() || this.f71394k) {
            return false;
        }
        j(moveEvent.getX(), moveEvent.getY(), currentDownEvent.getX(), currentDownEvent.getY());
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e11) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        performClick();
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        if (this.f71403y) {
            return false;
        }
        if (event.getAction() == 3 || event.getAction() == 1) {
            this.f71402x = false;
        } else if ((event.getAction() == 0 && this.f71393i > 1.0f) || (!this.f71402x && event.getPointerCount() > 1)) {
            v11.getParent().requestDisallowInterceptTouchEvent(true);
            this.f71402x = true;
        }
        this.f71396p.onTouchEvent(event);
        this.f71395o.onTouchEvent(event);
        if (event.getAction() == 1) {
            this.f71400v += this.f71398r;
            this.f71401w -= this.f71399s;
            this.f71398r = 0.0f;
            this.f71399s = 0.0f;
            h(event);
        }
        return true;
    }

    @Override // com.tplink.libtpvideorender.view.GLSurfaceViewGPU
    public void setDeviceIdMD5(String deviceIdMD5) {
        super.setDeviceIdMD5(deviceIdMD5);
    }

    public void setDisableTouchEvent(boolean disableTouchEvent) {
        this.f71403y = disableTouchEvent;
    }

    @Override // com.tplink.libtpvideorender.view.GLSurfaceViewGPU
    public void setVideoSize(int width, int height) {
        super.setVideoSize(width, height);
    }

    public void setVisionChangedCallback(c changedCallback) {
        this.f71397q = changedCallback;
    }

    public GestureSurfaceView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f71391f = 4.0f;
        this.f71392g = 1.0f;
        this.f71393i = 1.0f;
        this.f71394k = false;
        this.f71398r = 0.0f;
        this.f71399s = 0.0f;
        this.f71400v = 0.0f;
        this.f71401w = 0.0f;
        this.f71402x = false;
        this.f71403y = false;
        this.f71404z = context;
    }

    public void h(MotionEvent e11) {
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector detector) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e11) {
    }
}
