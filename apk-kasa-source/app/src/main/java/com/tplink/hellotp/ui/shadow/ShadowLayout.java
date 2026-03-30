package com.tplink.hellotp.ui.shadow;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.tplink.hellotp.util.a0;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class ShadowLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private ShadowProperty f22754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f22755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22756c;

    public ShadowLayout(@NonNull Context context) {
        super(context);
        this.f22755b = null;
        c(context, null, 0);
    }

    private int a(float f11) {
        return (int) a0.a(f11, getContext());
    }

    private void b(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.ShadowLayout, i11, 0);
        try {
            try {
                this.f22754a = new ShadowProperty();
                this.f22754a.setShadowColor(typedArrayObtainStyledAttributes.getColor(r.ShadowLayout_sl_shadow_color, -1442840576));
                this.f22754a.setShadowDx(typedArrayObtainStyledAttributes.getDimensionPixelSize(r.ShadowLayout_sl_shadow_dx, a(0.0f)));
                this.f22754a.setShadowDy(typedArrayObtainStyledAttributes.getDimensionPixelSize(r.ShadowLayout_sl_shadow_dy, a(0.5f)));
                this.f22754a.setShadowRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(r.ShadowLayout_sl_shadow_radius, a(3.0f)));
                this.f22754a.setShadowSide(typedArrayObtainStyledAttributes.getInt(r.ShadowLayout_sl_shadow_side, 4096));
                this.f22756c = typedArrayObtainStyledAttributes.getBoolean(r.ShadowLayout_sl_auto_apply, true);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void c(Context context, @Nullable AttributeSet attributeSet, int i11) {
        if (attributeSet != null) {
            b(context, attributeSet, i11);
        }
        if (this.f22756c) {
            d(true);
        }
    }

    public void d(boolean z11) {
        if (!z11) {
            if (this.f22755b instanceof a) {
                this.f22755b = null;
            }
            ViewCompat.setBackground(this, this.f22755b);
        } else {
            if (this.f22754a == null) {
                return;
            }
            a aVar = new a(this.f22754a, 0, 0.0f, 0.0f);
            Drawable background = getBackground();
            if (!(background instanceof a)) {
                this.f22755b = background;
            }
            ViewCompat.setBackground(this, aVar);
        }
        ViewCompat.setLayerType(this, 1, null);
    }

    public ShadowLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22755b = null;
        c(context, attributeSet, 0);
    }

    public ShadowLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22755b = null;
        c(context, attributeSet, i11);
    }
}
