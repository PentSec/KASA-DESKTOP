package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutBannerRecyclerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36844a;

    protected LayoutBannerRecyclerBinding(Object obj, View view, int i11, ImageView imageView) {
        super(obj, view, i11);
        this.f36844a = imageView;
    }

    @NonNull
    public static LayoutBannerRecyclerBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutBannerRecyclerBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (LayoutBannerRecyclerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_banner_recycler, viewGroup, z11, obj);
    }
}
