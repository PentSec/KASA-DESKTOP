package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.setting.base.SwipeRecyclerView;
import com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotNetworkManagementBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ToolBar f29315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final SwipeRecyclerView f29317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29318g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected RobotNetworkViewModel f29319i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29320k;

    protected ActivityRobotNetworkManagementBinding(Object obj, View view, int i11, ItemSettingLayoutNew itemSettingLayoutNew, ItemSettingLayoutNew itemSettingLayoutNew2, FrameLayout frameLayout, ToolBar toolBar, CameraLoadingView cameraLoadingView, SwipeRecyclerView swipeRecyclerView, AppCompatTextView appCompatTextView) {
        super(obj, view, i11);
        this.f29312a = itemSettingLayoutNew;
        this.f29313b = itemSettingLayoutNew2;
        this.f29314c = frameLayout;
        this.f29315d = toolBar;
        this.f29316e = cameraLoadingView;
        this.f29317f = swipeRecyclerView;
        this.f29318g = appCompatTextView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable RobotNetworkViewModel robotNetworkViewModel);
}
