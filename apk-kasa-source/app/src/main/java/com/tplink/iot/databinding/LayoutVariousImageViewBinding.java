package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutVariousImageViewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f38467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f38468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PAGView f38469c;

    protected LayoutVariousImageViewBinding(Object obj, View view, int i11, ImageView imageView, LottieAnimationView lottieAnimationView, PAGView pAGView) {
        super(obj, view, i11);
        this.f38467a = imageView;
        this.f38468b = lottieAnimationView;
        this.f38469c = pAGView;
    }
}
