package com.tplink.libbaseui.base.widget.colorbulb.light;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libbaseui.base.widget.colorbulb.BgRippleLayout;
import com.tplink.libbaseui.base.widget.colorbulb.LightBulbBgView;
import rz.f;
import rz.g;

/* JADX INFO: loaded from: classes6.dex */
public class LightBgAnimView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LightBulbBgView f65048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LightBulbBgView f65049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BgRippleLayout f65050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f65051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f65052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Animation f65053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Animation f65054g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f65055i;

    public LightBgAnimView(@NonNull Context context) {
        this(context, null);
    }

    public void setAnimValueChange(float f11) {
        BgRippleLayout bgRippleLayout = this.f65050c;
        if (bgRippleLayout != null) {
            bgRippleLayout.setAnimValue(f11);
        }
    }

    public void setBrightness(int i11) {
        this.f65048a.setBrightness(i11);
        this.f65049b.setBrightness(i11);
    }

    public void setColor(int i11) {
        this.f65048a.setColor(i11);
        this.f65049b.setColor(i11);
    }

    public void setLightEffectOn(boolean z11) {
        if (z11) {
            this.f65052e.setVisibility(0);
        } else {
            this.f65052e.setVisibility(8);
        }
    }

    public void setOn(boolean z11) {
        this.f65055i = z11;
    }

    public void setRunning(boolean z11) {
        BgRippleLayout bgRippleLayout = this.f65050c;
        if (bgRippleLayout != null) {
            bgRippleLayout.setRunning(z11);
        }
    }

    public void setStatus(boolean z11, int i11, int i12) {
        boolean z12 = this.f65055i;
        if (z12 != z11) {
            this.f65048a.setBgStatusAndColor(z12, i11, i12);
            this.f65049b.setBgStatusAndColor(z11, i11, i12);
            this.f65050c.setOn(z11);
        } else {
            this.f65048a.setColor(i11);
            this.f65049b.setColor(i11);
        }
        this.f65055i = z11;
    }

    public LightBgAnimView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LightBgAnimView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(g.view_light_bg_anim_layout, (ViewGroup) this, true);
        this.f65048a = (LightBulbBgView) findViewById(f.bg_view_bottom);
        this.f65049b = (LightBulbBgView) findViewById(f.bg_view_top);
        this.f65050c = (BgRippleLayout) findViewById(f.bg_ripple_layout);
        this.f65051d = findViewById(f.bg_bulb);
        this.f65052e = findViewById(f.bg_light_effect);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.f65053f = alphaAnimation;
        alphaAnimation.setDuration(500L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.f65054g = alphaAnimation2;
        alphaAnimation2.setDuration(500L);
    }
}
