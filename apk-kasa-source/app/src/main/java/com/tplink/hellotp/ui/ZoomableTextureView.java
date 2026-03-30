package com.tplink.hellotp.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.ScaleGestureDetector;
import android.view.TextureView;
import android.view.View;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class ZoomableTextureView extends TextureView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f22258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f22259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f22260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f22261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f22262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Matrix f22264g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScaleGestureDetector f22265i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f22266k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private PointF f22267o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PointF f22268p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f22269q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f22270r;

    private class b implements View.OnTouchListener {

        private class a extends ScaleGestureDetector.SimpleOnScaleGestureListener {
            private a() {
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x017b  */
            /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean onScale(android.view.ScaleGestureDetector r8) {
                /*
                    Method dump skipped, instruction units count: 535
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.ui.ZoomableTextureView.b.a.onScale(android.view.ScaleGestureDetector):boolean");
            }

            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                ZoomableTextureView.this.f22263f = 2;
                return true;
            }
        }

        public b() {
            ZoomableTextureView.this.f22266k = new float[9];
            ZoomableTextureView.this.f22265i = new ScaleGestureDetector(ZoomableTextureView.this.f22258a, new a());
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x00e1 A[PHI: r8
  0x00e1: PHI (r8v23 float) = (r8v9 float), (r8v18 float) binds: [B:29:0x00df, B:33:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00e3  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
            /*
                Method dump skipped, instruction units count: 327
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.ui.ZoomableTextureView.b.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    public ZoomableTextureView(Context context) {
        super(context);
        this.f22259b = 1.0f;
        this.f22260c = 8.0f;
        this.f22261d = 1.0f;
        this.f22262e = null;
        this.f22263f = 0;
        this.f22264g = new Matrix();
        this.f22267o = new PointF();
        this.f22268p = new PointF();
        this.f22258a = context;
        u(null);
    }

    static /* synthetic */ float t(ZoomableTextureView zoomableTextureView, float f11) {
        float f12 = zoomableTextureView.f22261d * f11;
        zoomableTextureView.f22261d = f12;
        return f12;
    }

    private void u(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = this.f22258a.getTheme().obtainStyledAttributes(attributeSet, r.ZoomableTextureView, 0, 0);
        try {
            this.f22259b = typedArrayObtainStyledAttributes.getFloat(r.ZoomableTextureView_minScale, this.f22259b);
            this.f22260c = typedArrayObtainStyledAttributes.getFloat(r.ZoomableTextureView_maxScale, this.f22260c);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(new b());
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            this.f22259b = r2.getInt("minScale");
            this.f22259b = r2.getInt("maxScale");
            parcelable = ((Bundle) parcelable).getParcelable("superState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        bundle.putFloat("minScale", this.f22259b);
        bundle.putFloat("maxScale", this.f22260c);
        return bundle;
    }

    public void setChildTouchListener(View view) {
        this.f22262e = view;
    }

    public void setMaxScale(float f11) {
        if (f11 >= 1.0f && f11 >= this.f22259b) {
            this.f22259b = f11;
            return;
        }
        throw new RuntimeException("maxScale can't be lower than 1 or minScale(" + this.f22259b + ")");
    }

    public void setMinScale(float f11) {
        if (f11 >= 1.0f && f11 <= this.f22260c) {
            this.f22259b = f11;
            return;
        }
        throw new RuntimeException("minScale can't be lower than 1 or larger than maxScale(" + this.f22260c + ")");
    }

    public ZoomableTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22259b = 1.0f;
        this.f22260c = 8.0f;
        this.f22261d = 1.0f;
        this.f22262e = null;
        this.f22263f = 0;
        this.f22264g = new Matrix();
        this.f22267o = new PointF();
        this.f22268p = new PointF();
        this.f22258a = context;
        u(attributeSet);
    }

    public ZoomableTextureView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22259b = 1.0f;
        this.f22260c = 8.0f;
        this.f22261d = 1.0f;
        this.f22262e = null;
        this.f22263f = 0;
        this.f22264g = new Matrix();
        this.f22267o = new PointF();
        this.f22268p = new PointF();
        this.f22258a = context;
        u(attributeSet);
    }
}
