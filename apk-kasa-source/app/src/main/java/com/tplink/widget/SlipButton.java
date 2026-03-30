package com.tplink.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import u7.h;

/* JADX INFO: loaded from: classes4.dex */
public class SlipButton extends View implements View.OnTouchListener, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f71999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f72000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f72001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f72002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f72003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f72004g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f72005i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f72006k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Rect f72007o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f72008p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Bitmap f72009q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Bitmap f72010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Bitmap f72011s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f72012v;

    public SlipButton(Context context) {
        super(context);
        this.f71998a = "SlipButton";
        this.f71999b = false;
        this.f72001d = false;
        this.f72008p = false;
        this.f72012v = false;
        a();
    }

    private void a() {
        this.f72009q = BitmapFactory.decodeResource(getResources(), h.split_on);
        this.f72010r = BitmapFactory.decodeResource(getResources(), h.split_off);
        this.f72011s = BitmapFactory.decodeResource(getResources(), h.split_1);
        this.f72006k = new Rect(0, 0, this.f72011s.getWidth(), this.f72011s.getHeight());
        this.f72007o = new Rect(this.f72010r.getWidth() - this.f72011s.getWidth(), 0, this.f72010r.getWidth(), this.f72011s.getHeight());
        setOnTouchListener(this);
        setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f72012v = true;
        this.f71999b = true ^ this.f71999b;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f11;
        float width;
        float width2;
        super.onDraw(canvas);
        Matrix matrix = new Matrix();
        Paint paint = new Paint();
        if (this.f72012v) {
            if (this.f71999b) {
                width2 = this.f72007o.left;
                canvas.drawBitmap(this.f72009q, matrix, paint);
            } else {
                width2 = this.f72006k.left;
                canvas.drawBitmap(this.f72010r, matrix, paint);
            }
            if (width2 < 0.0f) {
                width2 = 0.0f;
            } else if (width2 > this.f72009q.getWidth() - this.f72011s.getWidth()) {
                width2 = this.f72009q.getWidth() - this.f72011s.getWidth();
            }
            canvas.drawBitmap(this.f72011s, width2, 0.0f, paint);
            this.f72012v = false;
            return;
        }
        if (this.f72003f < this.f72009q.getWidth() / 2) {
            int width3 = this.f72011s.getWidth() / 2;
            canvas.drawBitmap(this.f72010r, matrix, paint);
        } else {
            this.f72009q.getWidth();
            int width4 = this.f72011s.getWidth() / 2;
            canvas.drawBitmap(this.f72009q, matrix, paint);
        }
        if (!this.f72001d) {
            if (this.f71999b) {
                f11 = this.f72007o.left;
                canvas.drawBitmap(this.f72009q, matrix, paint);
            } else {
                f11 = this.f72006k.left;
                canvas.drawBitmap(this.f72010r, matrix, paint);
            }
            width = f11;
        } else if (this.f72003f >= this.f72009q.getWidth()) {
            width = this.f72009q.getWidth() - (this.f72011s.getWidth() / 2);
        } else {
            float f12 = this.f72003f;
            width = f12 < 0.0f ? 0.0f : f12 - (this.f72011s.getWidth() / 2);
        }
        if (width < 0.0f) {
            width = 0.0f;
        } else if (width > this.f72009q.getWidth() - this.f72011s.getWidth()) {
            width = this.f72009q.getWidth() - this.f72011s.getWidth();
        }
        canvas.drawBitmap(this.f72011s, width, 0.0f, paint);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(this.f72009q.getWidth(), this.f72009q.getHeight());
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (motionEvent.getX() <= this.f72009q.getWidth() && motionEvent.getY() <= this.f72009q.getHeight()) {
                this.f72001d = true;
                this.f72002e = motionEvent.getX();
                float y11 = motionEvent.getY();
                this.f72004g = y11;
                this.f72003f = this.f72002e;
                this.f72005i = y11;
            }
            return false;
        }
        if (action == 1) {
            this.f72001d = false;
            boolean z11 = this.f71999b;
            if (motionEvent.getY() == this.f72004g && motionEvent.getX() == this.f72002e) {
                return false;
            }
            if (motionEvent.getX() >= this.f72009q.getWidth() / 2) {
                this.f72003f = this.f72009q.getWidth() - (this.f72011s.getWidth() / 2);
                this.f71999b = true;
            } else {
                this.f72003f -= this.f72011s.getWidth() / 2;
                this.f71999b = false;
            }
            if (this.f72008p && z11 != this.f71999b) {
                throw null;
            }
            invalidate();
            return true;
        }
        if (action == 2) {
            this.f72003f = motionEvent.getX();
            this.f72005i = motionEvent.getY();
        } else if (action == 3) {
            this.f72001d = false;
            boolean z12 = this.f71999b;
            if (this.f72003f >= this.f72009q.getWidth() / 2) {
                this.f72003f = this.f72009q.getWidth() - (this.f72011s.getWidth() / 2);
                this.f71999b = true;
            } else {
                this.f72003f -= this.f72011s.getWidth() / 2;
                this.f71999b = false;
            }
            if (this.f72008p && z12 != this.f71999b) {
                throw null;
            }
        }
        invalidate();
        return false;
    }

    public void setCheck(boolean z11) {
        this.f72000c = z11;
        this.f71999b = z11;
        invalidate();
    }

    public SlipButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f71998a = "SlipButton";
        this.f71999b = false;
        this.f72001d = false;
        this.f72008p = false;
        this.f72012v = false;
        a();
    }

    public SlipButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f71998a = "SlipButton";
        this.f71999b = false;
        this.f72001d = false;
        this.f72008p = false;
        this.f72012v = false;
        a();
    }
}
