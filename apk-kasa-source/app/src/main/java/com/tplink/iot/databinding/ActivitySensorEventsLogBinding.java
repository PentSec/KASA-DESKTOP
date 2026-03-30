package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.calendar.EventsLogCalendarView;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySensorEventsLogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPSmartRefreshLayout f29683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final EventsLogCalendarView f29685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f29686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f29687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f29688g;

    protected ActivitySensorEventsLogBinding(Object obj, View view, int i11, FrameLayout frameLayout, TPSmartRefreshLayout tPSmartRefreshLayout, RecyclerView recyclerView, EventsLogCalendarView eventsLogCalendarView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f29682a = frameLayout;
        this.f29683b = tPSmartRefreshLayout;
        this.f29684c = recyclerView;
        this.f29685d = eventsLogCalendarView;
        this.f29686e = textView;
        this.f29687f = textView2;
        this.f29688g = textView3;
    }
}
