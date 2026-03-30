package com.tplink.hellotp.ui;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;

/* JADX INFO: loaded from: classes3.dex */
public class ZoomLayout extends FrameLayout implements ScaleGestureDetector.OnScaleGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f22243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f22244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Mode f22245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f22246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f22247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f22248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f22249g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f22250i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f22251k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f22252o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f22253p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ZoomSettings f22254q;

    private enum Mode {
        NONE,
        DRAG,
        ZOOM
    }

    class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScaleGestureDetector f22256a;

        a(ScaleGestureDetector scaleGestureDetector) {
            this.f22256a = scaleGestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction() & 255;
            if (action != 0) {
                if (action == 1) {
                    ZoomLayout.this.f22245c = Mode.NONE;
                    ZoomLayout zoomLayout = ZoomLayout.this;
                    zoomLayout.f22252o = zoomLayout.f22250i;
                    ZoomLayout zoomLayout2 = ZoomLayout.this;
                    zoomLayout2.f22253p = zoomLayout2.f22251k;
                } else if (action != 2) {
                    if (action == 5) {
                        ZoomLayout.this.f22245c = Mode.ZOOM;
                    } else if (action == 6) {
                        ZoomLayout.this.f22245c = Mode.NONE;
                    }
                } else if (ZoomLayout.this.f22245c == Mode.DRAG) {
                    ZoomLayout.this.f22250i = motionEvent.getX() - ZoomLayout.this.f22248f;
                    ZoomLayout.this.f22251k = motionEvent.getY() - ZoomLayout.this.f22249g;
                }
            } else if (ZoomLayout.this.f22246d > 1.0f) {
                ZoomLayout.this.f22245c = Mode.DRAG;
                ZoomLayout.this.f22248f = motionEvent.getX() - ZoomLayout.this.f22252o;
                ZoomLayout.this.f22249g = motionEvent.getY() - ZoomLayout.this.f22253p;
            }
            this.f22256a.onTouchEvent(motionEvent);
            if (ZoomLayout.this.f22243a != null) {
                ZoomLayout.this.f22243a.onTouchEvent(motionEvent);
            }
            if ((ZoomLayout.this.f22245c == Mode.DRAG && ZoomLayout.this.f22246d >= 1.0f) || ZoomLayout.this.f22245c == Mode.ZOOM) {
                ZoomLayout.this.getParent().requestDisallowInterceptTouchEvent(true);
                float width = ((ZoomLayout.this.t().getWidth() - (ZoomLayout.this.t().getWidth() / ZoomLayout.this.f22246d)) / 2.0f) * ZoomLayout.this.f22246d;
                float height = ((ZoomLayout.this.t().getHeight() - (ZoomLayout.this.t().getHeight() / ZoomLayout.this.f22246d)) / 2.0f) * ZoomLayout.this.f22246d;
                ZoomLayout zoomLayout3 = ZoomLayout.this;
                zoomLayout3.f22250i = Math.min(Math.max(zoomLayout3.f22250i, -width), width);
                ZoomLayout zoomLayout4 = ZoomLayout.this;
                zoomLayout4.f22251k = Math.min(Math.max(zoomLayout4.f22251k, -height), height);
                r.e("ZoomLayout", "Width: " + ZoomLayout.this.t().getWidth() + ", scale " + ZoomLayout.this.f22246d + ", dx " + ZoomLayout.this.f22250i + ", max " + width);
                ZoomLayout.this.s();
            }
            return true;
        }
    }

    public ZoomLayout(Context context) {
        super(context);
        this.f22243a = null;
        this.f22244b = 8.0f;
        this.f22245c = Mode.NONE;
        this.f22246d = 1.0f;
        this.f22247e = 0.0f;
        this.f22248f = 0.0f;
        this.f22249g = 0.0f;
        this.f22250i = 0.0f;
        this.f22251k = 0.0f;
        this.f22252o = 0.0f;
        this.f22253p = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        t().setScaleX(this.f22246d);
        t().setScaleY(this.f22246d);
        t().setTranslationX(this.f22250i);
        t().setTranslationY(this.f22251k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View t() {
        return getChildAt(0);
    }

    public ZoomSettings getZoomSettings() {
        if (this.f22246d == 1.0f && this.f22250i == 0.0f && this.f22251k == 0.0f) {
            return null;
        }
        float width = t().getWidth();
        float width2 = t().getWidth();
        float f11 = this.f22246d;
        float f12 = ((width - (width2 / f11)) / 2.0f) * f11;
        float height = t().getHeight();
        float height2 = t().getHeight();
        float f13 = this.f22246d;
        ZoomSettings zoomSettings = new ZoomSettings(f13, this.f22250i / f12, this.f22251k / (((height - (height2 / f13)) / 2.0f) * f13));
        r.a("ZoomLayout", "getZoomSettings: " + Utils.A0(zoomSettings));
        return zoomSettings;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f22243a = null;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.containsKey("KEY_ZOOM_SETTING_STATE")) {
            setZoomSettings((ZoomSettings) bundle.getSerializable("KEY_ZOOM_SETTING_STATE"));
        }
        if (bundle.containsKey("KEY_SUPER_SAVED_STATE")) {
            super.onRestoreInstanceState(bundle.getParcelable("KEY_SUPER_SAVED_STATE"));
        }
    }

    @Override // android.view.View
    @Nullable
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("KEY_SUPER_SAVED_STATE", parcelableOnSaveInstanceState);
        ZoomSettings zoomSettings = getZoomSettings();
        if (zoomSettings != null) {
            bundle.putSerializable("KEY_ZOOM_SETTING_STATE", zoomSettings);
        }
        return bundle;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        r.e("ZoomLayout", "onScale" + scaleFactor);
        if (this.f22247e != 0.0f && Math.signum(scaleFactor) != Math.signum(this.f22247e)) {
            this.f22247e = 0.0f;
            return true;
        }
        float f11 = this.f22246d * scaleFactor;
        this.f22246d = f11;
        this.f22246d = Math.max(1.0f, Math.min(f11, this.f22244b));
        this.f22247e = scaleFactor;
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        r.e("ZoomLayout", "onScaleBegin");
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        r.e("ZoomLayout", "onScaleEnd");
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        r.e("ZoomLayout", "onSizeChanged: " + i11 + ", " + i12);
        ZoomSettings zoomSettings = this.f22254q;
        if (zoomSettings != null) {
            float scale = zoomSettings.getScale();
            this.f22246d = scale;
            float f11 = i11;
            float f12 = i12;
            this.f22250i = this.f22254q.getTranslateXRatio() * ((f11 - (f11 / scale)) / 2.0f) * scale;
            float translateYRatio = this.f22254q.getTranslateYRatio() * ((f12 - (f12 / scale)) / 2.0f) * scale;
            this.f22251k = translateYRatio;
            this.f22252o = this.f22250i;
            this.f22253p = translateYRatio;
            s();
        }
    }

    public void setChildTouchListener(View view) {
        this.f22243a = view;
    }

    public void setMaxZoom(float f11) {
        this.f22244b = f11;
    }

    public void setZoomSettings(ZoomSettings zoomSettings) {
        r.e("ZoomLayout", "setZoomSettings: " + Utils.A0(zoomSettings));
        this.f22254q = zoomSettings;
    }

    public void u(Context context) {
        setOnTouchListener(new a(new ScaleGestureDetector(context, this)));
    }

    public void v() {
        this.f22246d = 1.0f;
        this.f22250i = 0.0f;
        this.f22251k = 0.0f;
        s();
    }

    public ZoomLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22243a = null;
        this.f22244b = 8.0f;
        this.f22245c = Mode.NONE;
        this.f22246d = 1.0f;
        this.f22247e = 0.0f;
        this.f22248f = 0.0f;
        this.f22249g = 0.0f;
        this.f22250i = 0.0f;
        this.f22251k = 0.0f;
        this.f22252o = 0.0f;
        this.f22253p = 0.0f;
    }

    public ZoomLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22243a = null;
        this.f22244b = 8.0f;
        this.f22245c = Mode.NONE;
        this.f22246d = 1.0f;
        this.f22247e = 0.0f;
        this.f22248f = 0.0f;
        this.f22249g = 0.0f;
        this.f22250i = 0.0f;
        this.f22251k = 0.0f;
        this.f22252o = 0.0f;
        this.f22253p = 0.0f;
    }
}
