package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityHubAlarmLogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f27088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPSmartRefreshLayout f27089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f27090c;

    protected ActivityHubAlarmLogBinding(Object obj, View view, int i11, RecyclerView recyclerView, TPSmartRefreshLayout tPSmartRefreshLayout, TextView textView) {
        super(obj, view, i11);
        this.f27088a = recyclerView;
        this.f27089b = tPSmartRefreshLayout;
        this.f27090c = textView;
    }
}
