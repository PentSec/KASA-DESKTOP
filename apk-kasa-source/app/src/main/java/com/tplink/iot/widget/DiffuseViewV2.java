package com.tplink.iot.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DiffuseViewV2 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f62497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f62498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f62499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f62500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f62501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f62502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f62503g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f62504i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62505k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f62506o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f62507p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f62508q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<Integer> f62509r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List<Integer> f62510s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Paint f62511v;

    public DiffuseViewV2(Context context) {
        this(context, null);
    }

    private void a() {
        Paint paint = new Paint();
        this.f62511v = paint;
        paint.setAntiAlias(true);
    }

    public boolean b() {
        return this.f62504i;
    }

    public void c() {
        if (this.f62504i) {
            d();
        }
        this.f62504i = true;
        this.f62509r.add(255);
        this.f62510s.add(0);
        invalidate();
    }

    public void d() {
        this.f62504i = false;
        this.f62510s.clear();
        this.f62509r.clear();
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
        this.f62511v.setColor(this.f62497a);
        this.f62511v.setStyle(Paint.Style.STROKE);
        this.f62511v.setStrokeWidth(this.f62507p);
        int i11 = 0;
        while (true) {
            if (i11 >= this.f62509r.size()) {
                break;
            }
            Integer num = this.f62509r.get(i11);
            this.f62511v.setAlpha(num.intValue());
            Integer num2 = this.f62510s.get(i11);
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f62500d + num2.intValue(), this.f62511v);
            if (num.intValue() > 0 && num2.intValue() < this.f62502f.intValue()) {
                this.f62509r.set(i11, Integer.valueOf(num.intValue() - this.f62503g > 0 ? num.intValue() - this.f62503g : 1));
                this.f62510s.set(i11, Integer.valueOf(num2.intValue() + this.f62503g));
            }
            i11++;
        }
        if (!this.f62510s.isEmpty()) {
            List<Integer> list = this.f62510s;
            if (list.get(list.size() - 1).intValue() >= this.f62502f.intValue() / this.f62501e) {
                this.f62509r.add(255);
                this.f62510s.add(0);
            }
        }
        if (this.f62510s.size() >= 10) {
            this.f62510s.remove(0);
            this.f62509r.remove(0);
        }
        this.f62511v.setAlpha(255);
        this.f62511v.setColor(this.f62498b);
        if (this.f62508q) {
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f62500d, this.f62511v);
        }
        Bitmap bitmap = this.f62499c;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (getWidth() / 2) - (this.f62499c.getWidth() / 2), (getHeight() / 2) - (this.f62499c.getHeight() / 2), this.f62511v);
        }
        if (this.f62504i) {
            if (!this.f62505k) {
                invalidate();
            } else if (this.f62510s.size() <= this.f62506o) {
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
        this.f62506o = i11;
    }

    public void setColor(int i11) {
        this.f62497a = i11;
    }

    public void setCoreColor(int i11) {
        this.f62498b = i11;
    }

    public void setCoreImage(int i11) {
        this.f62499c = BitmapFactory.decodeResource(getResources(), i11);
    }

    public void setCoreRadius(int i11) {
        this.f62500d = i11;
    }

    public void setDiffuseSpeed(int i11) {
        this.f62503g = i11;
    }

    public void setDiffuseWidth(int i11) {
        this.f62501e = i11;
    }

    public void setIsAutoStop(boolean z11) {
        this.f62505k = z11;
    }

    public void setMaxWidth(int i11) {
        this.f62502f = Integer.valueOf(i11);
    }

    public DiffuseViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public DiffuseViewV2(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62497a = getResources().getColor(R.color.common_iot_main_blue);
        this.f62498b = getResources().getColor(R.color.common_iot_main_blue);
        this.f62500d = 100.0f;
        this.f62501e = 3;
        this.f62502f = 255;
        this.f62503g = 7;
        this.f62504i = false;
        this.f62505k = false;
        this.f62506o = 3;
        this.f62507p = 2;
        this.f62508q = false;
        this.f62509r = new ArrayList();
        this.f62510s = new ArrayList();
        a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.DiffuseViewV2, i11, 0);
        this.f62497a = typedArrayObtainStyledAttributes.getColor(1, this.f62497a);
        this.f62498b = typedArrayObtainStyledAttributes.getColor(2, this.f62498b);
        this.f62500d = typedArrayObtainStyledAttributes.getFloat(4, this.f62500d);
        this.f62501e = typedArrayObtainStyledAttributes.getInt(8, this.f62501e);
        this.f62502f = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(6, this.f62502f.intValue()));
        this.f62503g = typedArrayObtainStyledAttributes.getInt(7, this.f62503g);
        this.f62507p = typedArrayObtainStyledAttributes.getInt(0, this.f62507p);
        this.f62508q = typedArrayObtainStyledAttributes.getBoolean(5, this.f62508q);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, -1);
        if (resourceId != -1) {
            this.f62499c = BitmapFactory.decodeResource(getResources(), resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
