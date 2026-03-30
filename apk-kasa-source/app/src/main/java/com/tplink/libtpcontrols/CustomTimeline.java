package com.tplink.libtpcontrols;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class CustomTimeline extends View {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static float f68099s = 7.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static float f68100v = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f68101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f68102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f68107g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f68108i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f68109k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f68110o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f68111p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f68112q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f68113r;

    public CustomTimeline(Context context) {
        super(context);
    }

    private void a(Context context, AttributeSet attributeSet) {
        this.f68107g = new Paint();
        this.f68101a = false;
        this.f68102b = false;
        this.f68108i = false;
        this.f68109k = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.CustomTimeline);
        this.f68101a = typedArrayObtainStyledAttributes.getBoolean(n.CustomTimeline_drawTimeLineHead, false);
        this.f68102b = typedArrayObtainStyledAttributes.getBoolean(n.CustomTimeline_drawTimeLineEnd, false);
        this.f68103c = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.CustomTimeline_pointPadding, wb0.a.a(context, f68099s));
        this.f68104d = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.CustomTimeline_lineWidth, wb0.a.a(context, f68100v));
        this.f68105e = typedArrayObtainStyledAttributes.getColor(n.CustomTimeline_timePointColor, -7829368);
        this.f68106f = typedArrayObtainStyledAttributes.getColor(n.CustomTimeline_timeLineColor, -7829368);
        this.f68108i = typedArrayObtainStyledAttributes.getBoolean(n.CustomTimeline_timePointTop, false);
        this.f68109k = typedArrayObtainStyledAttributes.getBoolean(n.CustomTimeline_timePointLine, false);
        this.f68110o = typedArrayObtainStyledAttributes.getDimension(n.CustomTimeline_timePointMarginTop, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getTimePointPadding() {
        return this.f68103c;
    }

    public float getTimelineWidth() {
        return this.f68104d;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f11 = this.f68111p / 2.0f;
        float f12 = this.f68112q / 2.0f;
        int i11 = this.f68113r;
        float f13 = i11;
        int i12 = this.f68103c;
        float f14 = (f13 > ((float) i12) ? i12 : i11) / 2.0f;
        this.f68107g.setStrokeWidth(i12);
        this.f68107g.setStyle(Paint.Style.FILL);
        this.f68107g.setColor(this.f68105e);
        this.f68107g.setAntiAlias(true);
        if (this.f68108i) {
            canvas.drawCircle(f11, this.f68110o, f14, this.f68107g);
            if (this.f68109k) {
                this.f68107g.setStrokeWidth(this.f68104d);
                this.f68107g.setColor(this.f68106f);
                this.f68107g.setAntiAlias(true);
                canvas.drawLine(f11, f14 / 2.0f, f11, this.f68112q, this.f68107g);
                return;
            }
            return;
        }
        canvas.drawCircle(f11, f12, f14, this.f68107g);
        if (this.f68101a) {
            this.f68107g.setStrokeWidth(this.f68104d);
            this.f68107g.setColor(this.f68106f);
            this.f68107g.setAntiAlias(true);
            canvas.drawLine(f11, f12, f11, 0.0f, this.f68107g);
        }
        if (this.f68102b) {
            this.f68107g.setStrokeWidth(this.f68104d);
            this.f68107g.setColor(this.f68106f);
            this.f68107g.setAntiAlias(true);
            canvas.drawLine(f11, f12, f11, this.f68112q, this.f68107g);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f68111p = getWidth();
        int height = getHeight();
        this.f68112q = height;
        this.f68113r = Math.min(this.f68111p, height);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
    }

    public void setDrawTimelineEnd(boolean z11) {
        this.f68102b = z11;
        postInvalidate();
    }

    public void setDrawTimelineHead(boolean z11) {
        this.f68101a = z11;
        postInvalidate();
    }

    public void setPointTopMode(boolean z11) {
        this.f68108i = z11;
        postInvalidate();
    }

    public void setTimePointPadding(int i11) {
        this.f68103c = i11;
    }

    public void setTimelineDraw(boolean z11) {
        this.f68109k = z11;
        postInvalidate();
    }

    public void setTimelineWidth(int i11) {
        this.f68104d = i11;
    }

    public CustomTimeline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }
}
