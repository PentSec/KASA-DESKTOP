package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityLightStripSoftApResetHintBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f28064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f28065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f28066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f28067d;

    protected ActivityLightStripSoftApResetHintBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, LottieAnimationView lottieAnimationView, TextView textView) {
        super(obj, view, i11);
        this.f28064a = imageView;
        this.f28065b = imageView2;
        this.f28066c = lottieAnimationView;
        this.f28067d = textView;
    }
}
