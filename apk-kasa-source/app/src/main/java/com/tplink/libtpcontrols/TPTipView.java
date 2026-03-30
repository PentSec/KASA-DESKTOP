package com.tplink.libtpcontrols;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class TPTipView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f68586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f68587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f68588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f68589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f68590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f68591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f68592g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f68593i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f68594k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f68595o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f68596p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f68597q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f68598r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f68599s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a f68600v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f68601w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private a f68602x;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f68603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f68604b;

        public a(float f11, float f12) {
            this.f68603a = f11;
            this.f68604b = f12;
        }
    }

    public TPTipView(Context context) {
        super(context);
        this.f68586a = 550.0f;
        this.f68587b = 550.0f;
        this.f68588c = true;
    }

    private void a() {
        this.f68586a = getPaddingLeft() + (getWidth() / 2.0f);
        this.f68587b = getPaddingTop() + (getHeight() / 2.0f);
        this.f68589d = Math.min(getWidth() / 2, getHeight() / 2);
        b();
        c();
    }

    private void b() {
        Paint paint = new Paint();
        this.f68590e = paint;
        paint.setAntiAlias(true);
        this.f68590e.setStyle(Paint.Style.FILL);
        this.f68590e.setColor(this.f68593i);
        Paint paint2 = new Paint();
        this.f68591f = paint2;
        paint2.setAntiAlias(true);
        this.f68591f.setStyle(Paint.Style.FILL);
        this.f68591f.setColor(-1);
        this.f68591f.setStrokeWidth(this.f68594k);
        this.f68591f.setStrokeWidth(this.f68595o);
    }

    private void c() {
        float fCos = (float) (((double) this.f68589d) * 0.5d * Math.cos(Math.toRadians(10.0d)));
        float fSin = (float) (((double) this.f68589d) * 0.5d * Math.sin(Math.toRadians(10.0d)));
        float fSin2 = (float) (((double) this.f68589d) * 0.45d * Math.sin(Math.toRadians(16.0d)));
        float fCos2 = (float) (((double) this.f68589d) * 0.45d * Math.cos(Math.toRadians(16.0d)));
        float fCos3 = (float) (((double) this.f68589d) * 0.7d * Math.cos(Math.toRadians(24.0d)));
        float fSin3 = (float) (((double) this.f68589d) * 0.7d * Math.sin(Math.toRadians(24.0d)));
        this.f68596p = new a(this.f68586a - fCos, this.f68587b - fSin);
        this.f68597q = new a(this.f68586a - fSin2, this.f68587b + fCos2);
        this.f68598r = new a(this.f68586a + fCos3, this.f68587b - fSin3);
        float fCos4 = (float) (((double) this.f68589d) * 0.6d * Math.cos(Math.toRadians(45.0d)));
        float fSin4 = (float) (((double) this.f68589d) * 0.6d * Math.sin(Math.toRadians(45.0d)));
        this.f68599s = new a(this.f68586a - fCos4, this.f68587b - fSin4);
        this.f68600v = new a(this.f68586a + fCos4, this.f68587b + fSin4);
        this.f68601w = new a(this.f68586a - fCos4, this.f68587b + fSin4);
        this.f68602x = new a(this.f68586a + fCos4, this.f68587b - fSin4);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f68588c) {
            a();
            this.f68588c = false;
        }
        canvas.drawCircle(this.f68586a, this.f68587b, this.f68589d, this.f68590e);
        if (this.f68592g == 0) {
            a aVar = this.f68596p;
            float f11 = aVar.f68603a;
            float f12 = aVar.f68604b;
            a aVar2 = this.f68597q;
            canvas.drawLine(f11, f12, aVar2.f68603a, aVar2.f68604b, this.f68591f);
            a aVar3 = this.f68597q;
            float f13 = aVar3.f68603a;
            float f14 = aVar3.f68604b;
            a aVar4 = this.f68598r;
            canvas.drawLine(f13, f14, aVar4.f68603a, aVar4.f68604b, this.f68591f);
            return;
        }
        a aVar5 = this.f68599s;
        float f15 = aVar5.f68603a;
        float f16 = aVar5.f68604b;
        a aVar6 = this.f68600v;
        canvas.drawLine(f15, f16, aVar6.f68603a, aVar6.f68604b, this.f68591f);
        a aVar7 = this.f68601w;
        float f17 = aVar7.f68603a;
        float f18 = aVar7.f68604b;
        a aVar8 = this.f68602x;
        canvas.drawLine(f17, f18, aVar8.f68603a, aVar8.f68604b, this.f68591f);
    }

    public void setCirclePaint(int i11) {
        int color = getResources().getColor(i11);
        this.f68593i = color;
        this.f68590e.setColor(color);
        invalidate();
    }

    public void setLinePaint(int i11) {
        int color = getResources().getColor(i11);
        this.f68594k = color;
        this.f68591f.setColor(color);
        invalidate();
    }

    public void setTipType(int i11) {
        if (i11 != 0 && i11 == 1) {
            this.f68592g = 1;
        } else {
            this.f68592g = 0;
        }
        invalidate();
    }

    public TPTipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68586a = 550.0f;
        this.f68587b = 550.0f;
        this.f68588c = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPTipView);
        this.f68592g = typedArrayObtainStyledAttributes.getInt(n.TPTipView_tip_type, 0);
        this.f68593i = typedArrayObtainStyledAttributes.getColor(n.TPTipView_tip_circle_color, getResources().getColor(f.common_tplink_green));
        this.f68594k = typedArrayObtainStyledAttributes.getColor(n.TPTipView_tip_line_color, getResources().getColor(f.white));
        this.f68595o = typedArrayObtainStyledAttributes.getDimension(n.TPTipView_tip_line_width, 2.0f);
        typedArrayObtainStyledAttributes.recycle();
        a();
    }
}
