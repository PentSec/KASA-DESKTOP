package com.gc.materialdesign.views;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import r6.g;

/* JADX INFO: loaded from: classes.dex */
public class Switch extends CustomView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f3770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3771g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3772i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3773k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Bitmap f3774o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f3775p;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Switch.this.f3771g) {
                Switch.this.setChecked(false);
            } else {
                Switch.this.setChecked(true);
            }
        }
    }

    class b extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f3777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f3778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f3779c;

        public b(Context context) {
            super(context);
            setBackgroundResource(l1.b.background_switch_ball_uncheck);
        }

        public void a() {
            b();
            g gVarT = Switch.this.f3772i ? g.T(this, "x", Switch.this.f3770f.f3778b) : g.T(this, "x", Switch.this.f3770f.f3777a);
            gVarT.H(300L);
            gVarT.O();
        }

        public void b() {
            if (!Switch.this.f3772i) {
                setBackgroundResource(l1.b.background_switch_ball_uncheck);
            } else {
                setBackgroundResource(l1.b.background_checkbox);
                ((GradientDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(l1.c.shape_bacground)).setColor(Switch.this.f3769e);
            }
        }
    }

    public interface c {
    }

    public Switch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3769e = Color.parseColor("#4CAF50");
        this.f3771g = false;
        this.f3772i = false;
        this.f3773k = false;
        this.f3775p = false;
        setAttributes(attributeSet);
        setOnClickListener(new a());
    }

    private void f() {
        t6.a.c(this.f3770f, (getHeight() / 2) - (this.f3770f.getWidth() / 2));
        b bVar = this.f3770f;
        bVar.f3777a = t6.a.a(bVar);
        this.f3770f.f3778b = (getWidth() - (getHeight() / 2)) - (this.f3770f.getWidth() / 2);
        this.f3770f.f3779c = (getWidth() / 2) - (this.f3770f.getWidth() / 2);
        this.f3775p = true;
        this.f3770f.a();
    }

    protected int e() {
        int i11 = this.f3769e;
        int i12 = (i11 >> 16) & 255;
        int i13 = (i11 >> 8) & 255;
        int i14 = (i11 >> 0) & 255;
        int i15 = i12 - 30;
        if (i15 < 0) {
            i15 = 0;
        }
        int i16 = i13 - 30;
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = i14 - 30;
        return Color.argb(70, i15, i16, i17 >= 0 ? i17 : 0);
    }

    @Override // com.gc.materialdesign.views.CustomView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f3775p) {
            f();
        }
        if (this.f3774o == null) {
            this.f3774o = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
        }
        Canvas canvas2 = new Canvas(this.f3774o);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f3772i ? this.f3769e : Color.parseColor("#B0B0B0"));
        paint.setStrokeWidth(m1.a.a(2.0f, getResources()));
        canvas2.drawLine(getHeight() / 2, getHeight() / 2, getWidth() - (getHeight() / 2), getHeight() / 2, paint);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(getResources().getColor(R.color.transparent));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas2.drawCircle(t6.a.a(this.f3770f) + (this.f3770f.getWidth() / 2), t6.a.b(this.f3770f) + (this.f3770f.getHeight() / 2), this.f3770f.getWidth() / 2, paint2);
        canvas.drawBitmap(this.f3774o, 0.0f, 0.0f, new Paint());
        if (this.f3773k) {
            paint.setColor(this.f3771g ? e() : Color.parseColor("#446D6D6D"));
            canvas.drawCircle(t6.a.a(this.f3770f) + (this.f3770f.getWidth() / 2), getHeight() / 2, getHeight() / 2, paint);
        }
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            this.f3700c = true;
            if (motionEvent.getAction() == 0) {
                this.f3773k = true;
            } else if (motionEvent.getAction() == 2) {
                float x11 = motionEvent.getX();
                b bVar = this.f3770f;
                float f11 = bVar.f3777a;
                if (x11 < f11) {
                    x11 = f11;
                }
                float f12 = bVar.f3778b;
                if (x11 > f12) {
                    x11 = f12;
                }
                if (x11 > bVar.f3779c) {
                    this.f3772i = true;
                } else {
                    this.f3772i = false;
                }
                t6.a.c(bVar, x11);
                this.f3770f.b();
                if (motionEvent.getX() <= getWidth() && motionEvent.getX() >= 0.0f) {
                    this.f3700c = false;
                    this.f3773k = false;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.f3773k = false;
                this.f3700c = false;
                boolean z11 = this.f3772i;
                if (z11 != this.f3771g) {
                    this.f3771g = z11;
                }
                if (motionEvent.getX() <= getWidth() && motionEvent.getX() >= 0.0f) {
                    this.f3770f.a();
                }
            }
        }
        return true;
    }

    protected void setAttributes(AttributeSet attributeSet) {
        setBackgroundResource(l1.b.background_transparent);
        setMinimumHeight(m1.a.a(48.0f, getResources()));
        setMinimumWidth(m1.a.a(80.0f, getResources()));
        int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "background", -1);
        if (attributeResourceValue != -1) {
            setBackgroundColor(getResources().getColor(attributeResourceValue));
        } else {
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "background", -1);
            if (attributeIntValue != -1) {
                setBackgroundColor(attributeIntValue);
            }
        }
        boolean attributeBooleanValue = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res-auto", "check", false);
        this.f3771g = attributeBooleanValue;
        this.f3772i = attributeBooleanValue;
        this.f3770f = new b(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m1.a.a(20.0f, getResources()), m1.a.a(20.0f, getResources()));
        layoutParams.addRule(15, -1);
        this.f3770f.setLayoutParams(layoutParams);
        addView(this.f3770f);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f3769e = i11;
        if (isEnabled()) {
            this.f3699b = this.f3769e;
        }
    }

    public void setChecked(boolean z11) {
        invalidate();
        this.f3771g = z11;
        this.f3772i = z11;
        this.f3770f.a();
    }

    public void setOncheckListener(c cVar) {
    }
}
