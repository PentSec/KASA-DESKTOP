package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.dailysummary.viewmodel.SummaryHistoryViewModel;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySummaryHistoryBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f29917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f29918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f29919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f29920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f29921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29922g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TPSmartRefreshLayout f29923i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29924k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f29925o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29926p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f29927q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f29928r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected SummaryHistoryViewModel f29929s;

    protected ActivitySummaryHistoryBinding(Object obj, View view, int i11, LinearLayout linearLayout, TextView textView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, RecyclerView recyclerView, TPSmartRefreshLayout tPSmartRefreshLayout, ConstraintLayout constraintLayout, TextView textView2, ConstraintLayout constraintLayout2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f29916a = linearLayout;
        this.f29917b = textView;
        this.f29918c = imageView;
        this.f29919d = imageView2;
        this.f29920e = imageView3;
        this.f29921f = imageView4;
        this.f29922g = recyclerView;
        this.f29923i = tPSmartRefreshLayout;
        this.f29924k = constraintLayout;
        this.f29925o = textView2;
        this.f29926p = constraintLayout2;
        this.f29927q = textView3;
        this.f29928r = textView4;
    }

    public abstract void d(@Nullable SummaryHistoryViewModel summaryHistoryViewModel);
}
