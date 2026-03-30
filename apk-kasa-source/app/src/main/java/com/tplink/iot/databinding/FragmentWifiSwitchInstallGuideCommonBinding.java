package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentWifiSwitchInstallGuideCommonBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f36060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f36061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f36063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f36064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f36065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f36066g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f36067i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f36068k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final KasaLottieAnimationView f36069o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f36070p;

    protected FragmentWifiSwitchInstallGuideCommonBinding(Object obj, View view, int i11, Button button, Button button2, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, AppSVGImageView appSVGImageView, TextView textView, TextView textView2, KasaLottieAnimationView kasaLottieAnimationView) {
        super(obj, view, i11);
        this.f36060a = button;
        this.f36061b = button2;
        this.f36062c = imageView;
        this.f36063d = imageView2;
        this.f36064e = imageView3;
        this.f36065f = linearLayout;
        this.f36066g = appSVGImageView;
        this.f36067i = textView;
        this.f36068k = textView2;
        this.f36069o = kasaLottieAnimationView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
