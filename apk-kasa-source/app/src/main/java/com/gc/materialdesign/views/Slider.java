package com.gc.materialdesign.views;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class Slider extends CustomView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f3743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f3744g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3745i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3746k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d f3747o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f3748p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3749q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f3750r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3751s;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f3752a;

        a(int i11) {
            this.f3752a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            Slider.this.setValue(this.f3752a);
        }
    }

    class b extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f3754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f3755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f3756c;

        public b(Context context) {
            super(context);
            setBackgroundResource(l1.b.background_switch_ball_uncheck);
        }

        public void a() {
            if (Slider.this.f3751s == Slider.this.f3746k) {
                setBackgroundResource(l1.b.background_switch_ball_uncheck);
            } else {
                setBackgroundResource(l1.b.background_checkbox);
                ((GradientDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(l1.c.shape_bacground)).setColor(Slider.this.f3742e);
            }
        }
    }

    class c extends RelativeLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f3758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f3759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f3760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f3761d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f3762e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f3763f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f3764g;

        public c(Context context) {
            super(context);
            this.f3758a = true;
            this.f3759b = 0.0f;
            this.f3760c = 0.0f;
            this.f3761d = false;
            this.f3762e = 0.0f;
            this.f3763f = 0.0f;
            this.f3764g = 0.0f;
            setBackgroundColor(getResources().getColor(R.color.transparent));
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            if (!this.f3761d) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) Slider.this.f3747o.f3767b.getLayoutParams();
                float f11 = this.f3759b;
                layoutParams.height = ((int) f11) * 2;
                layoutParams.width = ((int) f11) * 2;
                Slider.this.f3747o.f3767b.setLayoutParams(layoutParams);
            }
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(Slider.this.f3742e);
            if (this.f3758a) {
                if (this.f3764g == 0.0f) {
                    this.f3764g = this.f3760c + (this.f3759b * 2.0f);
                }
                this.f3764g -= m1.a.a(6.0f, getResources());
                this.f3762e += m1.a.a(2.0f, getResources());
            }
            canvas.drawCircle(t6.a.a(Slider.this.f3743f) + m1.a.b((View) Slider.this.f3743f.getParent()) + (Slider.this.f3743f.getWidth() / 2), this.f3764g, this.f3762e, paint);
            if (this.f3758a && this.f3762e >= this.f3759b) {
                this.f3758a = false;
            }
            if (!this.f3758a) {
                t6.a.c(Slider.this.f3747o.f3767b, ((t6.a.a(Slider.this.f3743f) + m1.a.b((View) Slider.this.f3743f.getParent())) + (Slider.this.f3743f.getWidth() / 2)) - this.f3762e);
                t6.a.d(Slider.this.f3747o.f3767b, this.f3764g - this.f3762e);
                Slider.this.f3747o.f3767b.setText(Slider.this.f3751s + "");
            }
            invalidate();
        }
    }

    public interface e {
    }

    public Slider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3742e = Color.parseColor("#4CAF50");
        this.f3745i = 100;
        this.f3746k = 0;
        this.f3748p = false;
        this.f3749q = false;
        this.f3750r = false;
        this.f3751s = 0;
        setAttributes(attributeSet);
    }

    private void f() {
        t6.a.c(this.f3743f, (getHeight() / 2) - (this.f3743f.getWidth() / 2));
        b bVar = this.f3743f;
        bVar.f3754a = t6.a.a(bVar);
        this.f3743f.f3755b = (getWidth() - (getHeight() / 2)) - (this.f3743f.getWidth() / 2);
        this.f3743f.f3756c = (getWidth() / 2) - (this.f3743f.getWidth() / 2);
        this.f3748p = true;
    }

    public int getMax() {
        return this.f3745i;
    }

    public int getMin() {
        return this.f3746k;
    }

    public e getOnValueChangedListener() {
        return null;
    }

    public int getValue() {
        return this.f3751s;
    }

    @Override // android.view.View
    public void invalidate() {
        this.f3743f.invalidate();
        super.invalidate();
    }

    @Override // com.gc.materialdesign.views.CustomView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f3748p) {
            f();
        }
        Paint paint = new Paint();
        if (this.f3751s == this.f3746k) {
            if (this.f3744g == null) {
                this.f3744g = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Canvas canvas2 = new Canvas(this.f3744g);
            paint.setColor(Color.parseColor("#B0B0B0"));
            paint.setStrokeWidth(m1.a.a(2.0f, getResources()));
            canvas2.drawLine(getHeight() / 2, getHeight() / 2, getWidth() - (getHeight() / 2), getHeight() / 2, paint);
            Paint paint2 = new Paint();
            paint2.setColor(getResources().getColor(R.color.transparent));
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            canvas2.drawCircle(t6.a.a(this.f3743f) + (this.f3743f.getWidth() / 2), t6.a.b(this.f3743f) + (this.f3743f.getHeight() / 2), this.f3743f.getWidth() / 2, paint2);
            canvas.drawBitmap(this.f3744g, 0.0f, 0.0f, new Paint());
        } else {
            paint.setColor(Color.parseColor("#B0B0B0"));
            paint.setStrokeWidth(m1.a.a(2.0f, getResources()));
            canvas.drawLine(getHeight() / 2, getHeight() / 2, getWidth() - (getHeight() / 2), getHeight() / 2, paint);
            paint.setColor(this.f3742e);
            b bVar = this.f3743f;
            float f11 = bVar.f3755b - bVar.f3754a;
            int i11 = this.f3745i;
            int i12 = this.f3746k;
            canvas.drawLine(getHeight() / 2, getHeight() / 2, ((this.f3751s - i12) * (f11 / (i11 - i12))) + (getHeight() / 2), getHeight() / 2, paint);
        }
        if (this.f3749q && !this.f3750r) {
            paint.setColor(this.f3742e);
            paint.setAntiAlias(true);
            canvas.drawCircle(t6.a.a(this.f3743f) + (this.f3743f.getWidth() / 2), getHeight() / 2, getHeight() / 3, paint);
        }
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f3700c = true;
        if (isEnabled()) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                d dVar = this.f3747o;
                if (dVar != null && !dVar.isShowing()) {
                    this.f3747o.show();
                }
                if (motionEvent.getX() > getWidth() || motionEvent.getX() < 0.0f) {
                    this.f3749q = false;
                    this.f3700c = false;
                    d dVar2 = this.f3747o;
                    if (dVar2 != null) {
                        dVar2.dismiss();
                    }
                } else {
                    this.f3749q = true;
                    b bVar = this.f3743f;
                    int x11 = motionEvent.getX() > this.f3743f.f3755b ? this.f3745i : motionEvent.getX() < this.f3743f.f3754a ? this.f3746k : this.f3746k + ((int) ((motionEvent.getX() - this.f3743f.f3754a) / ((bVar.f3755b - bVar.f3754a) / (this.f3745i - this.f3746k))));
                    if (this.f3751s != x11) {
                        this.f3751s = x11;
                    }
                    float x12 = motionEvent.getX();
                    b bVar2 = this.f3743f;
                    float f11 = bVar2.f3754a;
                    if (x12 < f11) {
                        x12 = f11;
                    }
                    float f12 = bVar2.f3755b;
                    if (x12 > f12) {
                        x12 = f12;
                    }
                    t6.a.c(bVar2, x12);
                    this.f3743f.a();
                    d dVar3 = this.f3747o;
                    if (dVar3 != null) {
                        c cVar = dVar3.f3766a;
                        cVar.f3763f = x12;
                        cVar.f3760c = m1.a.c(this) - (getHeight() / 2);
                        this.f3747o.f3766a.f3759b = getHeight() / 2;
                        this.f3747o.f3767b.setText("");
                    }
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                d dVar4 = this.f3747o;
                if (dVar4 != null) {
                    dVar4.dismiss();
                }
                this.f3700c = false;
                this.f3749q = false;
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
        this.f3750r = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res-auto", "showNumberIndicator", false);
        this.f3746k = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res-auto", "min", 0);
        this.f3745i = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res-auto", "max", 0);
        this.f3751s = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res-auto", "value", this.f3746k);
        this.f3743f = new b(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m1.a.a(20.0f, getResources()), m1.a.a(20.0f, getResources()));
        layoutParams.addRule(15, -1);
        this.f3743f.setLayoutParams(layoutParams);
        addView(this.f3743f);
        if (this.f3750r) {
            this.f3747o = new d(getContext());
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f3742e = i11;
        if (isEnabled()) {
            this.f3699b = this.f3742e;
        }
    }

    public void setMax(int i11) {
        this.f3745i = i11;
    }

    public void setMin(int i11) {
        this.f3746k = i11;
    }

    public void setShowNumberIndicator(boolean z11) {
        this.f3750r = z11;
        this.f3747o = z11 ? new d(getContext()) : null;
    }

    public void setValue(int i11) {
        if (!this.f3748p) {
            post(new a(i11));
            return;
        }
        this.f3751s = i11;
        b bVar = this.f3743f;
        t6.a.c(bVar, ((i11 * ((bVar.f3755b - bVar.f3754a) / this.f3745i)) + (getHeight() / 2)) - (this.f3743f.getWidth() / 2));
        this.f3743f.a();
    }

    class d extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f3766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f3767b;

        public d(Context context) {
            super(context, R.style.Theme.Translucent);
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            super.dismiss();
            c cVar = this.f3766a;
            cVar.f3764g = 0.0f;
            cVar.f3762e = 0.0f;
            cVar.f3758a = true;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(l1.d.number_indicator_spinner);
            setCanceledOnTouchOutside(false);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(l1.c.number_indicator_spinner_content);
            c cVar = Slider.this.new c(getContext());
            this.f3766a = cVar;
            relativeLayout.addView(cVar);
            TextView textView = new TextView(getContext());
            this.f3767b = textView;
            textView.setTextColor(-1);
            this.f3767b.setGravity(17);
            relativeLayout.addView(this.f3767b);
            this.f3766a.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
        }
    }

    public void setOnValueChangedListener(e eVar) {
    }
}
