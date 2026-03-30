package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySelectDeviceModelBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29640b;

    protected ActivitySelectDeviceModelBinding(Object obj, View view, int i11, RecyclerView recyclerView, FrameLayout frameLayout) {
        super(obj, view, i11);
        this.f29639a = recyclerView;
        this.f29640b = frameLayout;
    }
}
