package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutRectLoadingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f37814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f37815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f37816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPCircleProgressBar f37817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f37818e;

    protected LayoutRectLoadingBinding(Object obj, View view, int i11, ImageView imageView, FrameLayout frameLayout, View view2, TPCircleProgressBar tPCircleProgressBar, TextView textView) {
        super(obj, view, i11);
        this.f37814a = imageView;
        this.f37815b = frameLayout;
        this.f37816c = view2;
        this.f37817d = tPCircleProgressBar;
        this.f37818e = textView;
    }

    @NonNull
    public static LayoutRectLoadingBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutRectLoadingBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (LayoutRectLoadingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_rect_loading, viewGroup, z11, obj);
    }
}
