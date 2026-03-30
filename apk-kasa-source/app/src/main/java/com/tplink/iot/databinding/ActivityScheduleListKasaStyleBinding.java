package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityScheduleListKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f29570b;

    protected ActivityScheduleListKasaStyleBinding(Object obj, View view, int i11, RecyclerView recyclerView, PullToRefreshContainer pullToRefreshContainer) {
        super(obj, view, i11);
        this.f29569a = recyclerView;
        this.f29570b = pullToRefreshContainer;
    }
}
