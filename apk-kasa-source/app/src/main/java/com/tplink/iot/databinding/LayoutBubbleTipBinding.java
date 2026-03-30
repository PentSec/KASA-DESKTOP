package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutBubbleTipBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f36868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f36869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f36870c;

    protected LayoutBubbleTipBinding(Object obj, View view, int i11, LinearLayout linearLayout, View view2, TextView textView) {
        super(obj, view, i11);
        this.f36868a = linearLayout;
        this.f36869b = view2;
        this.f36870c = textView;
    }

    @NonNull
    public static LayoutBubbleTipBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutBubbleTipBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (LayoutBubbleTipBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_bubble_tip, viewGroup, z11, obj);
    }
}
