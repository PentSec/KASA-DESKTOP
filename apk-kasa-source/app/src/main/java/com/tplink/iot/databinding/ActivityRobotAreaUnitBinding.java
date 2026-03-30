package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.ToolBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotAreaUnitBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ToolBar f28974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28975b;

    protected ActivityRobotAreaUnitBinding(Object obj, View view, int i11, ToolBar toolBar, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f28974a = toolBar;
        this.f28975b = recyclerView;
    }
}
