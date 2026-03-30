package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaSoftapWifiListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SwipeRefreshLayout f27612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f27613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f27614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f27615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27617g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27618i;

    protected ActivityKasaSoftapWifiListBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, SwipeRefreshLayout swipeRefreshLayout, ImageView imageView, RecyclerView recyclerView, TextView textView, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3) {
        super(obj, view, i11);
        this.f27611a = textViewPlus;
        this.f27612b = swipeRefreshLayout;
        this.f27613c = imageView;
        this.f27614d = recyclerView;
        this.f27615e = textView;
        this.f27616f = textViewPlus2;
        this.f27617g = textViewPlus3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
