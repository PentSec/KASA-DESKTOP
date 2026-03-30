package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DiffuseView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f64491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f64492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f64493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f64494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f64496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64497g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f64498i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f64499k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f64500o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f64501p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<Integer> f64502q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<Integer> f64503r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Paint f64504s;

    public DiffuseView(Context context) {
        this(context, null);
    }

    private void a() {
        Paint paint = new Paint();
        this.f64504s = paint;
        paint.setAntiAlias(true);
        this.f64502q.add(255);
        this.f64503r.add(0);
    }

    public boolean b() {
        return this.f64498i;
    }

    public void c() {
        this.f64498i = true;
        invalidate();
    }

    public void d() {
        this.f64498i = false;
        this.f64503r.clear();
        this.f64502q.clear();
        this.f64502q.add(255);
        this.f64503r.add(0);
        invalidate();
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f64504s.setColor(this.f64491a);
        this.f64504s.setStyle(Paint.Style.STROKE);
        this.f64504s.setStrokeWidth(2.0f);
        float fIntValue = 255.0f / this.f64496f.intValue();
        int i11 = 0;
        while (true) {
            if (i11 >= this.f64502q.size()) {
                break;
            }
            Integer num = this.f64502q.get(i11);
            this.f64504s.setAlpha(num.intValue());
            Integer num2 = this.f64503r.get(i11);
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f64494d + num2.intValue(), this.f64504s);
            if (num.intValue() > 0 && num2.intValue() < this.f64496f.intValue()) {
                if (this.f64501p) {
                    this.f64502q.set(i11, Integer.valueOf(num.intValue() - this.f64497g > 0 ? num.intValue() - this.f64497g : 1));
                } else {
                    this.f64502q.set(i11, Integer.valueOf(255 - ((int) (((float) this.f64503r.get(i11).intValue()) * fIntValue)) > 0 ? 255 - ((int) (this.f64503r.get(i11).intValue() * fIntValue)) : 1));
                }
                this.f64503r.set(i11, Integer.valueOf(num2.intValue() + this.f64497g));
            }
            i11++;
        }
        List<Integer> list = this.f64503r;
        if (list.get(list.size() - 1).intValue() >= this.f64496f.intValue() / this.f64495e) {
            this.f64502q.add(255);
            this.f64503r.add(0);
        }
        if (this.f64503r.size() >= 10) {
            this.f64503r.remove(0);
            this.f64502q.remove(0);
        }
        this.f64504s.setAlpha(255);
        this.f64504s.setColor(this.f64492b);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f64494d, this.f64504s);
        Bitmap bitmap = this.f64493c;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (getWidth() / 2) - (this.f64493c.getWidth() / 2), (getHeight() / 2) - (this.f64493c.getHeight() / 2), this.f64504s);
        }
        if (this.f64498i) {
            if (!this.f64499k) {
                invalidate();
            } else if (this.f64503r.size() <= this.f64500o) {
                invalidate();
            } else {
                d();
            }
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        if (z11) {
            invalidate();
        }
    }

    public void setAutoStopSize(int i11) {
        this.f64500o = i11;
    }

    public void setColor(int i11) {
        this.f64491a = i11;
    }

    public void setCoreColor(int i11) {
        this.f64492b = i11;
    }

    public void setCoreImage(int i11) {
        this.f64493c = BitmapFactory.decodeResource(getResources(), i11);
    }

    public void setCoreRadius(int i11) {
        this.f64494d = i11;
    }

    public void setDiffuseSpeed(int i11) {
        this.f64497g = i11;
    }

    public void setDiffuseWidth(int i11) {
        this.f64495e = i11;
    }

    public void setIsAutoStop(boolean z11) {
        this.f64499k = z11;
    }

    public void setMaxWidth(int i11) {
        this.f64496f = Integer.valueOf(i11);
    }

    public void setNormalFadeMode(boolean z11) {
        this.f64501p = z11;
    }

    public DiffuseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public DiffuseView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Resources resources = getResources();
        int i12 = rz.d.common_iot_main_blue;
        this.f64491a = resources.getColor(i12);
        this.f64492b = getResources().getColor(i12);
        this.f64494d = 100.0f;
        this.f64495e = 3;
        this.f64496f = 255;
        this.f64497g = 7;
        this.f64498i = false;
        this.f64499k = false;
        this.f64500o = 3;
        this.f64501p = true;
        this.f64502q = new ArrayList();
        this.f64503r = new ArrayList();
        a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz.k.DiffuseView, i11, 0);
        this.f64491a = typedArrayObtainStyledAttributes.getColor(rz.k.DiffuseView_diffuse_color, this.f64491a);
        this.f64492b = typedArrayObtainStyledAttributes.getColor(rz.k.DiffuseView_diffuse_coreColor, this.f64492b);
        this.f64494d = typedArrayObtainStyledAttributes.getFloat(rz.k.DiffuseView_diffuse_coreRadius, this.f64494d);
        this.f64495e = typedArrayObtainStyledAttributes.getInt(rz.k.DiffuseView_diffuse_width, this.f64495e);
        this.f64496f = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(rz.k.DiffuseView_diffuse_maxWidth, this.f64496f.intValue()));
        this.f64497g = typedArrayObtainStyledAttributes.getInt(rz.k.DiffuseView_diffuse_speed, this.f64497g);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(rz.k.DiffuseView_diffuse_coreImage, -1);
        if (resourceId != -1) {
            this.f64493c = BitmapFactory.decodeResource(getResources(), resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
