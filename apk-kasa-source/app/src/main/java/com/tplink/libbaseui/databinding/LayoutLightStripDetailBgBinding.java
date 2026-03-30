package com.tplink.libbaseui.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.lightstrip.LightStripDetailBgView;
import com.tplink.libbaseui.base.widget.lightstrip.RippleRevealFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public abstract class LayoutLightStripDetailBgBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RippleRevealFrameLayout f65348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f65349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LightStripDetailBgView f65350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f65351d;

    protected LayoutLightStripDetailBgBinding(Object obj, View view, int i11, RippleRevealFrameLayout rippleRevealFrameLayout, View view2, LightStripDetailBgView lightStripDetailBgView, View view3) {
        super(obj, view, i11);
        this.f65348a = rippleRevealFrameLayout;
        this.f65349b = view2;
        this.f65350c = lightStripDetailBgView;
        this.f65351d = view3;
    }
}
