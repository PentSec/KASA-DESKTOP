package com.tplink.hellotp.ui.shadow;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: ShadowViewDrawable.java */
/* JADX INFO: loaded from: classes3.dex */
class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f22757a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ShadowProperty f22761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RectF f22763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f22764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f22765i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RectF f22758b = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private PorterDuffXfermode f22766j = new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT);

    public a(ShadowProperty shadowProperty, int i11, float f11, float f12) {
        this.f22761e = shadowProperty;
        this.f22762f = shadowProperty.getShadowOffset();
        this.f22764h = f11;
        this.f22765i = f12;
        Paint paint = new Paint();
        this.f22757a = paint;
        paint.setAntiAlias(true);
        this.f22757a.setFilterBitmap(true);
        this.f22757a.setDither(true);
        this.f22757a.setStyle(Paint.Style.FILL);
        this.f22757a.setColor(i11);
        this.f22757a.setShadowLayer(shadowProperty.getShadowRadius(), shadowProperty.getShadowDx(), shadowProperty.getShadowDy(), shadowProperty.getShadowColor());
        this.f22763g = new RectF();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f22757a.setXfermode(null);
        canvas.drawRoundRect(this.f22763g, this.f22764h, this.f22765i, this.f22757a);
        this.f22757a.setXfermode(this.f22766j);
        canvas.drawRoundRect(this.f22763g, this.f22764h, this.f22765i, this.f22757a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int i11 = rect.right;
        int i12 = rect.left;
        if (i11 - i12 > 0) {
            int i13 = rect.bottom;
            int i14 = rect.top;
            if (i13 - i14 > 0) {
                RectF rectF = this.f22758b;
                float f11 = i12;
                rectF.left = f11;
                float f12 = i11;
                rectF.right = f12;
                float f13 = i14;
                rectF.top = f13;
                float f14 = i13;
                rectF.bottom = f14;
                this.f22759c = (int) (f12 - f11);
                this.f22760d = (int) (f14 - f13);
                int shadowSide = this.f22761e.getShadowSide();
                this.f22763g = new RectF((shadowSide & 1) == 1 ? this.f22762f : 0, (shadowSide & 16) == 16 ? this.f22762f : 0, this.f22759c - ((shadowSide & 256) == 256 ? this.f22762f : 0), this.f22760d - ((shadowSide & 4096) == 4096 ? this.f22762f : 0));
                invalidateSelf();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
