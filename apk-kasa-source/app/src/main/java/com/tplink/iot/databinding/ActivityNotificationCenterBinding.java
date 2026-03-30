package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityNotificationCenterBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LayoutCategoryMsgCenterHeadBinding f28498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LayoutToolbarMessageEditBinding f28499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f28500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f28504g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f28505i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f28506k;

    protected ActivityNotificationCenterBinding(Object obj, View view, int i11, LayoutCategoryMsgCenterHeadBinding layoutCategoryMsgCenterHeadBinding, LayoutToolbarMessageEditBinding layoutToolbarMessageEditBinding, View view2, LinearLayout linearLayout, RecyclerView recyclerView, RecyclerView recyclerView2, PullToRefreshContainer pullToRefreshContainer, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f28498a = layoutCategoryMsgCenterHeadBinding;
        this.f28499b = layoutToolbarMessageEditBinding;
        this.f28500c = view2;
        this.f28501d = linearLayout;
        this.f28502e = recyclerView;
        this.f28503f = recyclerView2;
        this.f28504g = pullToRefreshContainer;
        this.f28505i = textView;
        this.f28506k = textView2;
    }
}
