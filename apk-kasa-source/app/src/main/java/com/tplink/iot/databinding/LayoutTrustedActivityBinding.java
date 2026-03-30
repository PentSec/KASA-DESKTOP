package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutTrustedActivityBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f38333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f38334b;

    protected LayoutTrustedActivityBinding(Object obj, View view, int i11, PullToRefreshContainer pullToRefreshContainer, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f38333a = pullToRefreshContainer;
        this.f38334b = recyclerView;
    }
}
