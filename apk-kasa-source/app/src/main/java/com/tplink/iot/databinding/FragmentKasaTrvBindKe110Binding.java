package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaTrvBindKe110Binding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButtonFullScreenWidth f33248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f33249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f33250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f33251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f33254g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33255i;

    protected FragmentKasaTrvBindKe110Binding(Object obj, View view, int i11, TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth, TextView textView, ImageView imageView, NestedScrollView nestedScrollView, RecyclerView recyclerView, TextViewPlus textViewPlus, TextView textView2) {
        super(obj, view, i11);
        this.f33248a = tPRefreshableButtonFullScreenWidth;
        this.f33249b = textView;
        this.f33250c = imageView;
        this.f33251d = nestedScrollView;
        this.f33252e = recyclerView;
        this.f33253f = textViewPlus;
        this.f33254g = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
