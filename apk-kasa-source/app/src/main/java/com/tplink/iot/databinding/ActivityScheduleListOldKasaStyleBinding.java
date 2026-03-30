package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityScheduleListOldKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f29577b;

    protected ActivityScheduleListOldKasaStyleBinding(Object obj, View view, int i11, RecyclerView recyclerView, PullToRefreshContainer pullToRefreshContainer) {
        super(obj, view, i11);
        this.f29576a = recyclerView;
        this.f29577b = pullToRefreshContainer;
    }
}
