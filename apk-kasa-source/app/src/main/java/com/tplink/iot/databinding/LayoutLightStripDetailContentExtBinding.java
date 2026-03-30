package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel;
import com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout;
import com.tplink.libbaseui.base.widget.lightstrip.LightStripControllerLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutLightStripDetailContentExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LightStripControllerLayout f37452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LightingEffectPresetLayout f37453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f37454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f37455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f37457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f37458g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f37459i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37460k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected LightStripDetailViewModel f37461o;

    protected LayoutLightStripDetailContentExtBinding(Object obj, View view, int i11, LightStripControllerLayout lightStripControllerLayout, LightingEffectPresetLayout lightingEffectPresetLayout, LottieAnimationView lottieAnimationView, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f37452a = lightStripControllerLayout;
        this.f37453b = lightingEffectPresetLayout;
        this.f37454c = lottieAnimationView;
        this.f37455d = imageView;
        this.f37456e = linearLayout;
        this.f37457f = relativeLayout;
        this.f37458g = textView;
        this.f37459i = textView2;
    }
}
