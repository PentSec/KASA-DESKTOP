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
public class ResetSwitch extends CustomView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f22141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    b f22142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Bitmap f22143g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f22144i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f22145k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f22146o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f22147p;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ResetSwitch resetSwitch = ResetSwitch.this;
            if (resetSwitch.f22144i) {
                resetSwitch.setChecked(false);
            } else {
                resetSwitch.setChecked(true);
            }
        }
    }

    class b extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f22149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f22150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f22151c;

        public b(Context context) {
            super(context);
            setBackgroundResource(u7.h.reset_switch_ball_uncheck);
        }

        public void a() {
            b();
            ResetSwitch resetSwitch = ResetSwitch.this;
            r6.g gVarT = resetSwitch.f22144i ? r6.g.T(this, "x", resetSwitch.f22142f.f22150b) : r6.g.T(this, "x", resetSwitch.f22142f.f22149a);
            gVarT.H(300L);
            gVarT.O();
        }

        public void b() {
            if (!ResetSwitch.this.f22144i) {
                setBackgroundResource(u7.h.reset_switch_ball_uncheck);
            } else {
                setBackgroundResource(u7.h.background_checkbox);
                ((GradientDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(u7.i.shape_bacground)).setColor(ResetSwitch.this.f22141e);
            }
        }
    }

    public interface c {
    }

    public ResetSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22141e = Color.parseColor("#4CAF50");
        this.f22144i = false;
        this.f22145k = false;
        this.f22146o = false;
        this.f22147p = false;
        setAttributes(attributeSet);
        setOnClickListener(new a());
    }

    private void b() {
        t6.a.c(this.f22142f, (getHeight() / 2) - (this.f22142f.getWidth() / 2));
        b bVar = this.f22142f;
        bVar.f22149a = t6.a.a(bVar);
        this.f22142f.f22150b = (getWidth() - (getHeight() / 2)) - (this.f22142f.getWidth() / 2);
        this.f22142f.f22151c = (getWidth() / 2) - (this.f22142f.getWidth() / 2);
        this.f22147p = true;
        this.f22142f.a();
    }

    protected int a() {
        int i11 = this.f22141e;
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
        if (!this.f22147p) {
            b();
        }
        if (this.f22143g == null) {
            this.f22143g = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
        }
        Canvas canvas2 = new Canvas(this.f22143g);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(Color.parseColor("#ced7db"));
        paint.setStrokeWidth(m1.a.a(2.0f, getResources()));
        canvas2.drawLine(getHeight() / 2, getHeight() / 2, getWidth() - (getHeight() / 2), getHeight() / 2, paint);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(getResources().getColor(R.color.transparent));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas2.drawCircle(t6.a.a(this.f22142f) + (this.f22142f.getWidth() / 2), t6.a.b(this.f22142f) + (this.f22142f.getHeight() / 2), this.f22142f.getWidth() / 2, paint2);
        canvas.drawBitmap(this.f22143g, 0.0f, 0.0f, new Paint());
        if (this.f22146o) {
            paint.setColor(this.f22144i ? a() : Color.parseColor("#446D6D6D"));
            canvas.drawCircle(t6.a.a(this.f22142f) + (this.f22142f.getWidth() / 2), getHeight() / 2, getHeight() / 2, paint);
        }
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            this.f22061c = true;
            if (motionEvent.getAction() == 0) {
                this.f22146o = true;
            } else if (motionEvent.getAction() == 2) {
                float x11 = motionEvent.getX();
                b bVar = this.f22142f;
                float f11 = bVar.f22149a;
                if (x11 < f11) {
                    x11 = f11;
                }
                float f12 = bVar.f22150b;
                if (x11 > f12) {
                    x11 = f12;
                }
                if (x11 > bVar.f22151c) {
                    this.f22144i = true;
                } else {
                    this.f22144i = false;
                }
                t6.a.c(bVar, x11);
                this.f22142f.b();
                if (motionEvent.getX() <= getWidth() && motionEvent.getX() >= 0.0f) {
                    this.f22061c = false;
                    this.f22146o = false;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.f22146o = false;
                this.f22061c = false;
                boolean z11 = this.f22145k;
                boolean z12 = this.f22144i;
                if (z11 != z12) {
                    this.f22145k = z12;
                }
                if (motionEvent.getX() <= getWidth() && motionEvent.getX() >= 0.0f) {
                    this.f22142f.a();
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
        this.f22144i = attributeBooleanValue;
        this.f22145k = attributeBooleanValue;
        this.f22142f = new b(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m1.a.a(20.0f, getResources()), m1.a.a(20.0f, getResources()));
        layoutParams.addRule(15, -1);
        this.f22142f.setLayoutParams(layoutParams);
        addView(this.f22142f);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f22141e = i11;
        if (isEnabled()) {
            this.f22060b = this.f22141e;
        }
    }

    public void setChecked(boolean z11) {
        invalidate();
        this.f22144i = z11;
        this.f22142f.a();
    }

    public void setOncheckListener(c cVar) {
    }
}
