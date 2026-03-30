package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotTriggerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34545b;

    protected FragmentRobotTriggerBinding(Object obj, View view, int i11, RecyclerView recyclerView, RecyclerView recyclerView2) {
        super(obj, view, i11);
        this.f34544a = recyclerView;
        this.f34545b = recyclerView2;
    }
}
