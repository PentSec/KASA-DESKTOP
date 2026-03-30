package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityWeeklyReportHistoryBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f30573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Toolbar f30574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final SwipeRefreshLayout f30576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f30577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f30578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected WeeklyReportViewModel f30579g;

    protected ActivityWeeklyReportHistoryBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, Toolbar toolbar, TextView textView, SwipeRefreshLayout swipeRefreshLayout, RecyclerView recyclerView, TextView textView2) {
        super(obj, view, i11);
        this.f30573a = cameraLoadingView;
        this.f30574b = toolbar;
        this.f30575c = textView;
        this.f30576d = swipeRefreshLayout;
        this.f30577e = recyclerView;
        this.f30578f = textView2;
    }

    public abstract void d(@Nullable WeeklyReportViewModel weeklyReportViewModel);
}
