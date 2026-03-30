package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityLoginRecordBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f28184b;

    protected ActivityLoginRecordBinding(Object obj, View view, int i11, RecyclerView recyclerView, PullToRefreshContainer pullToRefreshContainer) {
        super(obj, view, i11);
        this.f28183a = recyclerView;
        this.f28184b = pullToRefreshContainer;
    }
}
