package com.tplink.iot.kasadevices.kasahub.widget;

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
import oo.b;

/* JADX INFO: loaded from: classes4.dex */
public class RippleDiffuseView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f42634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f42635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f42636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f42637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f42638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f42639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f42640g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f42641i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f42642k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f42643o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f42644p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f42645q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f42646r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List<Integer> f42647s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<Integer> f42648v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Paint f42649w;

    public RippleDiffuseView(Context context) {
        this(context, null);
    }

    private void a() {
        Paint paint = new Paint();
        this.f42649w = paint;
        paint.setAntiAlias(true);
    }

    public void b() {
        if (this.f42641i) {
            c();
        }
        this.f42641i = true;
        this.f42647s.add(255);
        this.f42648v.add(0);
        invalidate();
    }

    public void c() {
        this.f42641i = false;
        this.f42648v.clear();
        this.f42647s.clear();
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
        this.f42649w.setColor(this.f42634a);
        this.f42649w.setStyle(Paint.Style.FILL);
        this.f42649w.setStrokeWidth(this.f42644p);
        int i11 = 0;
        while (true) {
            if (i11 >= this.f42647s.size()) {
                break;
            }
            int iIntValue = (int) (this.f42647s.get(i11).intValue() * (this.f42646r / 255.0f));
            this.f42649w.setAlpha(iIntValue);
            Integer num = this.f42648v.get(i11);
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.f42637d + num.intValue(), this.f42649w);
            if (iIntValue > 0 && num.intValue() < this.f42639f.intValue()) {
                int iIntValue2 = 255 - ((int) (((num.intValue() + this.f42640g) / this.f42639f.intValue()) * 255.0f));
                this.f42647s.set(i11, Integer.valueOf(iIntValue2 > 0 ? iIntValue2 : 1));
                this.f42648v.set(i11, Integer.valueOf(num.intValue() + this.f42640g));
            }
            i11++;
        }
        if (!this.f42648v.isEmpty()) {
            List<Integer> list = this.f42648v;
            if (list.get(list.size() - 1).intValue() >= this.f42639f.intValue() / this.f42638e) {
                this.f42647s.add(255);
                this.f42648v.add(0);
            }
        }
        if (this.f42648v.size() >= 10) {
            this.f42648v.remove(0);
            this.f42647s.remove(0);
        }
        this.f42649w.setAlpha(255);
        this.f42649w.setColor(this.f42635b);
        if (this.f42645q) {
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f42637d, this.f42649w);
        }
        Bitmap bitmap = this.f42636c;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (getWidth() / 2) - (this.f42636c.getWidth() / 2), (getHeight() / 2) - (this.f42636c.getHeight() / 2), this.f42649w);
        }
        if (this.f42641i) {
            if (!this.f42642k) {
                invalidate();
            } else if (this.f42648v.size() <= this.f42643o) {
                invalidate();
            } else {
                c();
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
        this.f42643o = i11;
    }

    public void setColor(int i11) {
        this.f42634a = i11;
    }

    public void setCoreColor(int i11) {
        this.f42635b = i11;
    }

    public void setCoreImage(int i11) {
        this.f42636c = BitmapFactory.decodeResource(getResources(), i11);
    }

    public void setCoreRadius(int i11) {
        this.f42637d = i11;
    }

    public void setDiffuseSpeed(int i11) {
        this.f42640g = i11;
    }

    public void setDiffuseWidth(int i11) {
        this.f42638e = i11;
    }

    public void setIsAutoStop(boolean z11) {
        this.f42642k = z11;
    }

    public void setMaxAlpha(int i11) {
        if (i11 <= 0) {
            this.f42646r = 1;
        } else {
            this.f42646r = Math.min(i11, 255);
        }
    }

    public void setMaxWidth(int i11) {
        this.f42639f = Integer.valueOf(i11);
    }

    public RippleDiffuseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public RippleDiffuseView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f42634a = getResources().getColor(R.color.common_iot_main_blue);
        this.f42635b = getResources().getColor(R.color.common_iot_main_blue);
        this.f42637d = 100.0f;
        this.f42638e = 3;
        this.f42639f = 255;
        this.f42640g = 7;
        this.f42641i = false;
        this.f42642k = false;
        this.f42643o = 3;
        this.f42644p = 2;
        this.f42645q = false;
        this.f42646r = 255;
        this.f42647s = new ArrayList();
        this.f42648v = new ArrayList();
        a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.RippleDiffuseView, i11, 0);
        this.f42634a = typedArrayObtainStyledAttributes.getColor(1, this.f42634a);
        this.f42635b = typedArrayObtainStyledAttributes.getColor(2, this.f42635b);
        this.f42637d = typedArrayObtainStyledAttributes.getFloat(4, this.f42637d);
        this.f42638e = typedArrayObtainStyledAttributes.getInt(9, this.f42638e);
        this.f42639f = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(7, this.f42639f.intValue()));
        this.f42640g = typedArrayObtainStyledAttributes.getInt(8, this.f42640g);
        this.f42644p = typedArrayObtainStyledAttributes.getInt(0, this.f42644p);
        this.f42645q = typedArrayObtainStyledAttributes.getBoolean(5, this.f42645q);
        setMaxAlpha(typedArrayObtainStyledAttributes.getInt(6, this.f42646r));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, -1);
        if (resourceId != -1) {
            this.f42636c = BitmapFactory.decodeResource(getResources(), resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
