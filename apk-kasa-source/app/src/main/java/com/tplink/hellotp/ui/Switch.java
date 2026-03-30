package com.tplink.hellotp.ui;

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

/* JADX INFO: loaded from: classes3.dex */
public class Switch extends CustomView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f22178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    b f22179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Bitmap f22180g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f22181i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f22182k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f22183o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f22184p;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Switch r22 = Switch.this;
            if (r22.f22181i) {
                r22.setChecked(false);
            } else {
                r22.setChecked(true);
            }
        }
    }

    class b extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f22186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f22187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f22188c;

        public b(Context context) {
            super(context);
            setBackgroundResource(u7.h.switch_ball_uncheck);
        }

        public void a() {
            b();
            Switch r02 = Switch.this;
            r6.g gVarT = r02.f22181i ? r6.g.T(this, "x", r02.f22179f.f22187b) : r6.g.T(this, "x", r02.f22179f.f22186a);
            gVarT.H(300L);
            gVarT.O();
        }

        public void b() {
            if (!Switch.this.f22181i) {
                setBackgroundResource(u7.h.switch_ball_uncheck);
            } else {
                setBackgroundResource(u7.h.background_checkbox);
                ((GradientDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(u7.i.shape_bacground)).setColor(Switch.this.f22178e);
            }
        }
    }

    public interface c {
    }

    public Switch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22178e = Color.parseColor("#4CAF50");
        this.f22181i = false;
        this.f22182k = false;
        this.f22183o = false;
        this.f22184p = false;
        setAttributes(attributeSet);
        setOnClickListener(new a());
    }

    private void b() {
        t6.a.c(this.f22179f, (getHeight() / 2) - (this.f22179f.getWidth() / 2));
        b bVar = this.f22179f;
        bVar.f22186a = t6.a.a(bVar);
        this.f22179f.f22187b = (getWidth() - (getHeight() / 2)) - (this.f22179f.getWidth() / 2);
        this.f22179f.f22188c = (getWidth() / 2) - (this.f22179f.getWidth() / 2);
        this.f22184p = true;
        this.f22179f.a();
    }

    protected int a() {
        int i11 = this.f22178e;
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

    @Override // com.tplink.hellotp.ui.CustomView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f22184p) {
            b();
        }
        if (this.f22180g == null) {
            this.f22180g = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
        }
        Canvas canvas2 = new Canvas(this.f22180g);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f22181i ? this.f22178e : Color.parseColor("#536D79"));
        paint.setStrokeWidth(m1.a.a(2.0f, getResources()));
        canvas2.drawLine(getHeight() / 2, getHeight() / 2, getWidth() - (getHeight() / 2), getHeight() / 2, paint);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(getResources().getColor(R.color.transparent));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas2.drawCircle(t6.a.a(this.f22179f) + (this.f22179f.getWidth() / 2), t6.a.b(this.f22179f) + (this.f22179f.getHeight() / 2), this.f22179f.getWidth() / 2, paint2);
        canvas.drawBitmap(this.f22180g, 0.0f, 0.0f, new Paint());
        if (this.f22183o) {
            paint.setColor(this.f22181i ? a() : Color.parseColor("#446D6D6D"));
            canvas.drawCircle(t6.a.a(this.f22179f) + (this.f22179f.getWidth() / 2), getHeight() / 2, getHeight() / 2, paint);
        }
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            this.f22061c = true;
            if (motionEvent.getAction() == 0) {
                this.f22183o = true;
            } else if (motionEvent.getAction() == 2) {
                float x11 = motionEvent.getX();
                b bVar = this.f22179f;
                float f11 = bVar.f22186a;
                if (x11 < f11) {
                    x11 = f11;
                }
                float f12 = bVar.f22187b;
                if (x11 > f12) {
                    x11 = f12;
                }
                if (x11 > bVar.f22188c) {
                    this.f22181i = true;
                } else {
                    this.f22181i = false;
                }
                t6.a.c(bVar, x11);
                this.f22179f.b();
                if (motionEvent.getX() <= getWidth() && motionEvent.getX() >= 0.0f) {
                    this.f22061c = false;
                    this.f22183o = false;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.f22183o = false;
                this.f22061c = false;
                boolean z11 = this.f22182k;
                boolean z12 = this.f22181i;
                if (z11 != z12) {
                    this.f22182k = z12;
                }
                if (motionEvent.getX() <= getWidth() && motionEvent.getX() >= 0.0f) {
                    this.f22179f.a();
                }
            }
        }
        return true;
    }

    protected void setAttributes(AttributeSet attributeSet) {
        setBackgroundResource(u7.h.background_transparent);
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
        this.f22181i = attributeBooleanValue;
        this.f22182k = attributeBooleanValue;
        this.f22179f = new b(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m1.a.a(20.0f, getResources()), m1.a.a(20.0f, getResources()));
        layoutParams.addRule(15, -1);
        this.f22179f.setLayoutParams(layoutParams);
        addView(this.f22179f);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f22178e = i11;
        if (isEnabled()) {
            this.f22060b = this.f22178e;
        }
    }

    public void setChecked(boolean z11) {
        invalidate();
        this.f22181i = z11;
        this.f22179f.a();
    }

    public void setOncheckListener(c cVar) {
    }
}
