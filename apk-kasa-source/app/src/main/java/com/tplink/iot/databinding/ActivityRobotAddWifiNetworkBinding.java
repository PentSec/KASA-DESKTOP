package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.ToolBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotAddWifiNetworkBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ToolBar f28955b;

    protected ActivityRobotAddWifiNetworkBinding(Object obj, View view, int i11, FrameLayout frameLayout, ToolBar toolBar) {
        super(obj, view, i11);
        this.f28954a = frameLayout;
        this.f28955b = toolBar;
    }
}
