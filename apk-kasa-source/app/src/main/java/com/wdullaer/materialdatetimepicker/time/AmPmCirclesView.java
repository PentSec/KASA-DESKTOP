package com.wdullaer.materialdatetimepicker.time;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
public class AmPmCirclesView extends View {
    private int A;
    private int B;
    private int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f73887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f73890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f73892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f73893g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f73894i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f73895k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f73896o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f73897p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f73898q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f73899r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f73900s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f73901v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f73902w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f73903x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f73904y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f73905z;

    public AmPmCirclesView(Context context) {
        super(context);
        this.f73887a = new Paint();
        this.f73901v = false;
    }

    public int a(float f11, float f12) {
        if (!this.f73902w) {
            return -1;
        }
        int i11 = this.A;
        int i12 = (int) ((f12 - i11) * (f12 - i11));
        int i13 = this.f73904y;
        float f13 = i12;
        if (((int) Math.sqrt(((f11 - i13) * (f11 - i13)) + f13)) <= this.f73903x && !this.f73899r) {
            return 0;
        }
        int i14 = this.f73905z;
        return (((int) Math.sqrt((double) (((f11 - ((float) i14)) * (f11 - ((float) i14))) + f13))) > this.f73903x || this.f73900s) ? -1 : 1;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (getWidth() == 0 || !this.f73901v) {
            return;
        }
        if (!this.f73902w) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int iMin = (int) (Math.min(width, height) * this.f73895k);
            int i16 = (int) (iMin * this.f73896o);
            this.f73903x = i16;
            int i17 = (int) (((double) height) + (((double) i16) * 0.75d));
            this.f73887a.setTextSize((i16 * 3) / 4);
            int i18 = this.f73903x;
            this.A = (i17 - (i18 / 2)) + iMin;
            this.f73904y = (width - iMin) + i18;
            this.f73905z = (width + iMin) - i18;
            this.f73902w = true;
        }
        int i19 = this.f73890d;
        int i21 = this.f73891e;
        int i22 = this.B;
        if (i22 == 0) {
            i11 = this.f73894i;
            i13 = this.f73888b;
            i14 = 255;
            i15 = i19;
            i12 = i21;
            i21 = this.f73892f;
        } else if (i22 == 1) {
            int i23 = this.f73894i;
            int i24 = this.f73888b;
            i12 = this.f73892f;
            i14 = i24;
            i13 = 255;
            i15 = i23;
            i11 = i19;
        } else {
            i11 = i19;
            i12 = i21;
            i13 = 255;
            i14 = 255;
            i15 = i11;
        }
        int i25 = this.H;
        if (i25 == 0) {
            i11 = this.f73889c;
            i13 = this.f73888b;
        } else if (i25 == 1) {
            i15 = this.f73889c;
            i14 = this.f73888b;
        }
        if (this.f73899r) {
            i21 = this.f73893g;
            i11 = i19;
        }
        if (this.f73900s) {
            i12 = this.f73893g;
        } else {
            i19 = i15;
        }
        this.f73887a.setColor(i11);
        this.f73887a.setAlpha(i13);
        canvas.drawCircle(this.f73904y, this.A, this.f73903x, this.f73887a);
        this.f73887a.setColor(i19);
        this.f73887a.setAlpha(i14);
        canvas.drawCircle(this.f73905z, this.A, this.f73903x, this.f73887a);
        this.f73887a.setColor(i21);
        float fDescent = this.A - (((int) (this.f73887a.descent() + this.f73887a.ascent())) / 2);
        canvas.drawText(this.f73897p, this.f73904y, fDescent, this.f73887a);
        this.f73887a.setColor(i12);
        canvas.drawText(this.f73898q, this.f73905z, fDescent, this.f73887a);
    }

    public void setAmOrPm(int i11) {
        this.B = i11;
    }

    public void setAmOrPmPressed(int i11) {
        this.H = i11;
    }
}
