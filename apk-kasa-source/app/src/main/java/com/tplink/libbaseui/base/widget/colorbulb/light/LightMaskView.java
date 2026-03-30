package com.tplink.libbaseui.base.widget.colorbulb.light;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import rz.h;

/* JADX INFO: loaded from: classes6.dex */
public class LightMaskView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f65080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f65081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Path f65082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f65083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f65084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f65085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f65086g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f65087i;

    public LightMaskView(@NonNull Context context) {
        this(context, null);
    }

    private void b(Canvas canvas, float f11) {
        int height = (int) (((((double) (100.0f - f11)) * 1.0d) * ((double) getHeight())) / 100.0d);
        this.f65082c.reset();
        this.f65082c.addRect(0.0f, height, getWidth(), getHeight(), Path.Direction.CCW);
        canvas.clipPath(this.f65082c);
    }

    public void a(float f11) {
        if (this.f65084e) {
            this.f65086g = this.f65085f * f11;
        } else {
            this.f65086g = this.f65085f * (1.0f - f11);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        float f11;
        if (this.f65087i) {
            b(canvas, this.f65086g);
        } else {
            if (this.f65084e) {
                int i11 = this.f65083d;
                if (i11 < 3) {
                    i11 = 3;
                }
                f11 = i11;
            } else {
                f11 = 0.0f;
            }
            b(canvas, f11);
        }
        super.dispatchDraw(canvas);
    }

    public int getBrightness() {
        return this.f65083d;
    }

    public void setBrightness(int i11) {
        if (i11 < 1) {
            return;
        }
        this.f65083d = i11;
        invalidate();
    }

    public void setRunning(boolean z11) {
        this.f65087i = z11;
    }

    public void setStatusAndBrightnessChange(boolean z11, int i11) {
        this.f65085f = z11 ? i11 : this.f65083d;
        this.f65084e = z11;
        this.f65083d = i11;
        invalidate();
    }

    public void setTintColor(int i11) {
        DrawableCompat.setTint(this.f65081b, i11);
    }

    public LightMaskView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LightMaskView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f65083d = 50;
        ImageView imageView = new ImageView(context);
        this.f65080a = imageView;
        addView(imageView, new FrameLayout.LayoutParams(-2, -2));
        Drawable drawableWrap = DrawableCompat.wrap(getResources().getDrawable(h.color_bulb_on_top_top, context.getTheme()));
        this.f65081b = drawableWrap;
        DrawableCompat.setTint(drawableWrap, -1);
        this.f65080a.setImageDrawable(this.f65081b);
        this.f65082c = new Path();
    }

    public void setBrightness(boolean z11, int i11) {
        if (i11 < 1) {
            return;
        }
        this.f65083d = i11;
        this.f65084e = z11;
        invalidate();
    }
}
