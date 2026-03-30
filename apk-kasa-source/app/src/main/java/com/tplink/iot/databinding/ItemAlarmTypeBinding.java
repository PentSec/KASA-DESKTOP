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
import ar.a;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemAlarmTypeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f36141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f36144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f36145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected a f36146f;

    protected ItemAlarmTypeBinding(Object obj, View view, int i11, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, LottieAnimationView lottieAnimationView, TextView textView) {
        super(obj, view, i11);
        this.f36141a = frameLayout;
        this.f36142b = imageView;
        this.f36143c = imageView2;
        this.f36144d = lottieAnimationView;
        this.f36145e = textView;
    }

    @NonNull
    public static ItemAlarmTypeBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemAlarmTypeBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ItemAlarmTypeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_alarm_type, viewGroup, z11, obj);
    }

    public abstract void f(@Nullable a aVar);
}
