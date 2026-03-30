package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDiscoveredDevicesBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f26528a;

    protected ActivityDiscoveredDevicesBinding(Object obj, View view, int i11, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f26528a = recyclerView;
    }
}
