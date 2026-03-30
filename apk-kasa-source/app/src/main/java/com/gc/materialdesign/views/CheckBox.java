package com.gc.materialdesign.views;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class CheckBox extends CustomView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f3689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    b f3690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f3691g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f3692i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f3693k;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f3694a;

        a(boolean z11) {
            this.f3694a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            CheckBox.this.setChecked(this.f3694a);
            CheckBox.this.setPressed(false);
            CheckBox checkBox = CheckBox.this;
            checkBox.b(checkBox.getResources().getColor(R.color.transparent));
        }
    }

    class b extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Bitmap f3696a;

        public b(Context context) {
            super(context);
            setBackgroundResource(l1.b.background_checkbox_uncheck);
            this.f3696a = BitmapFactory.decodeResource(context.getResources(), l1.b.sprite_check);
        }

        public void a() {
            if (!CheckBox.this.f3692i) {
                setBackgroundResource(l1.b.background_checkbox_uncheck);
            } else {
                setBackgroundResource(l1.b.background_checkbox_check);
                ((GradientDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(l1.c.shape_bacground)).setColor(CheckBox.this.f3689e);
            }
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            CheckBox checkBox = CheckBox.this;
            if (checkBox.f3692i) {
                int i11 = checkBox.f3693k;
                if (i11 < 11) {
                    checkBox.f3693k = i11 + 1;
                    invalidate();
                }
            } else {
                int i12 = checkBox.f3693k;
                if (i12 >= 0) {
                    checkBox.f3693k = i12 - 1;
                    invalidate();
                }
                if (CheckBox.this.f3693k == -1) {
                    invalidate();
                    a();
                }
            }
            int i13 = CheckBox.this.f3693k;
            canvas.drawBitmap(this.f3696a, new Rect(i13 * 40, 0, (i13 * 40) + 40, 40), new Rect(0, 0, getWidth() - 2, getHeight()), (Paint) null);
        }
    }

    public interface c {
    }

    public CheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3689e = Color.parseColor("#4CAF50");
        this.f3691g = false;
        this.f3692i = false;
        this.f3693k = 0;
        setAttributes(attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i11) {
        ((GradientDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(l1.c.shape_bacground)).setColor(i11);
    }

    protected int c() {
        int i11 = this.f3689e;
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

    @Override // android.view.View
    public void invalidate() {
        this.f3690f.invalidate();
        super.invalidate();
    }

    @Override // com.gc.materialdesign.views.CustomView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3691g) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(this.f3692i ? c() : Color.parseColor("#446D6D6D"));
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, getWidth() / 2, paint);
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        invalidate();
        if (isEnabled()) {
            this.f3700c = true;
            if (motionEvent.getAction() == 0) {
                b(this.f3692i ? c() : Color.parseColor("#446D6D6D"));
            } else if (motionEvent.getAction() == 1) {
                b(getResources().getColor(R.color.transparent));
                this.f3691g = false;
                if (motionEvent.getX() <= getWidth() && motionEvent.getX() >= 0.0f && motionEvent.getY() <= getHeight() && motionEvent.getY() >= 0.0f) {
                    this.f3700c = false;
                    boolean z11 = !this.f3692i;
                    this.f3692i = z11;
                    if (z11) {
                        this.f3693k = 0;
                    }
                    if (z11) {
                        this.f3690f.a();
                    }
                }
            }
        }
        return true;
    }

    protected void setAttributes(AttributeSet attributeSet) {
        setBackgroundResource(l1.b.background_checkbox);
        setMinimumHeight(m1.a.a(48.0f, getResources()));
        setMinimumWidth(m1.a.a(48.0f, getResources()));
        int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "background", -1);
        if (attributeResourceValue != -1) {
            setBackgroundColor(getResources().getColor(attributeResourceValue));
        } else {
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "background", -1);
            if (attributeIntValue != -1) {
                setBackgroundColor(attributeIntValue);
            }
        }
        post(new a(attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res-auto", "check", false)));
        b bVar = new b(getContext());
        this.f3690f = bVar;
        bVar.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m1.a.a(20.0f, getResources()), m1.a.a(20.0f, getResources()));
        layoutParams.addRule(13, -1);
        this.f3690f.setLayoutParams(layoutParams);
        addView(this.f3690f);
        int attributeResourceValue2 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "text", -1);
        String string = attributeResourceValue2 != -1 ? getResources().getString(attributeResourceValue2) : attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "text");
        if (string != null) {
            layoutParams.removeRule(13);
            layoutParams.addRule(15, -1);
            TextView textView = new TextView(getContext());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(1, this.f3690f.getId());
            layoutParams2.addRule(15, -1);
            layoutParams2.setMargins(10, 0, 0, 0);
            textView.setLayoutParams(layoutParams2);
            textView.setText(string);
            addView(textView);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f3689e = i11;
        if (isEnabled()) {
            this.f3699b = this.f3689e;
        }
        b(i11);
    }

    public void setChecked(boolean z11) {
        invalidate();
        this.f3692i = z11;
        setPressed(false);
        b(getResources().getColor(R.color.transparent));
        if (z11) {
            this.f3693k = 0;
        }
        if (z11) {
            this.f3690f.a();
        }
    }

    public void setOncheckListener(c cVar) {
    }
}
