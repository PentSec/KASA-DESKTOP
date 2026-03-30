package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.kasa_android.R;
import vq.SirenTypeItem;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemSirenTypeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f36697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f36700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f36701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected SirenTypeItem f36702f;

    protected ItemSirenTypeBinding(Object obj, View view, int i11, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, LottieAnimationView lottieAnimationView, TextView textView) {
        super(obj, view, i11);
        this.f36697a = frameLayout;
        this.f36698b = imageView;
        this.f36699c = imageView2;
        this.f36700d = lottieAnimationView;
        this.f36701e = textView;
    }

    @NonNull
    public static ItemSirenTypeBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSirenTypeBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ItemSirenTypeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_siren_type, viewGroup, z11, obj);
    }

    public abstract void f(@Nullable SirenTypeItem sirenTypeItem);
}
