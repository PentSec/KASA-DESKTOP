package com.tplink.libbaseui.base.widget.colorbulb;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import rz.e;
import rz.h;

/* JADX INFO: loaded from: classes6.dex */
public class LightBulbBgView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f65016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f65017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f65018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f65019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f65020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f65021f;

    public LightBulbBgView(Context context) {
        this(context, null);
    }

    private void setMaskAlphaByBrightness(int i11) {
        this.f65021f.setVisibility(0);
        this.f65021f.setAlpha((float) ((((double) (100 - i11)) * 1.0d) / 100.0d));
    }

    public int getColor() {
        return this.f65016a;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f65020e) {
            this.f65017b.setColor(this.f65016a);
            float width = getWidth() / 2;
            float height = getHeight() / 2;
            int i11 = this.f65016a;
            this.f65017b.setShader(new RadialGradient(width, height, (float) Math.sqrt((width * width) + (height * height)), new int[]{(i11 & 16777215) | (-1291845632), (i11 & 16777215) | 134217728}, (float[]) null, Shader.TileMode.MIRROR));
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f65017b);
        }
    }

    public void setBgStatusAndColor(boolean z11, int i11, int i12) {
        this.f65020e = z11;
        if (z11) {
            setBackground(this.f65019d);
            setMaskAlphaByBrightness(i12);
        } else {
            setBackground(this.f65018c);
            this.f65021f.setVisibility(8);
        }
        this.f65016a = i11;
        invalidate();
    }

    public void setBrightness(int i11) {
        if (this.f65020e) {
            setMaskAlphaByBrightness(i11);
        }
    }

    public void setColor(int i11) {
        this.f65016a = i11;
        invalidate();
    }

    public LightBulbBgView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LightBulbBgView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f65017b = new Paint(1);
        this.f65018c = ResourcesCompat.getDrawable(context.getResources(), h.bulb_bg_off, null);
        this.f65019d = ResourcesCompat.getDrawable(context.getResources(), h.bulb_bg_on, null);
        setBackground(this.f65018c);
        View view = new View(context);
        this.f65021f = view;
        view.setBackground(ResourcesCompat.getDrawable(context.getResources(), e.shape_bg_color_bulb_mask, null));
        addView(this.f65021f, new FrameLayout.LayoutParams(-1, -1));
    }
}
