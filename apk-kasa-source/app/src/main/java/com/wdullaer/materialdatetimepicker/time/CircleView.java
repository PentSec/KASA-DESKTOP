package com.wdullaer.materialdatetimepicker.time;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
public class CircleView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f73906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f73907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f73909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f73910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f73911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f73912g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f73913i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f73914k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f73915o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f73916p;

    public CircleView(Context context) {
        super(context);
        this.f73906a = new Paint();
        this.f73912g = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (getWidth() == 0 || !this.f73912g) {
            return;
        }
        if (!this.f73913i) {
            this.f73914k = getWidth() / 2;
            this.f73915o = getHeight() / 2;
            int iMin = (int) (Math.min(this.f73914k, r0) * this.f73910e);
            this.f73916p = iMin;
            if (!this.f73907b) {
                this.f73915o = (int) (((double) this.f73915o) - (((double) ((int) (iMin * this.f73911f))) * 0.75d));
            }
            this.f73913i = true;
        }
        this.f73906a.setColor(this.f73908c);
        canvas.drawCircle(this.f73914k, this.f73915o, this.f73916p, this.f73906a);
        this.f73906a.setColor(this.f73909d);
        canvas.drawCircle(this.f73914k, this.f73915o, 8.0f, this.f73906a);
    }
}
