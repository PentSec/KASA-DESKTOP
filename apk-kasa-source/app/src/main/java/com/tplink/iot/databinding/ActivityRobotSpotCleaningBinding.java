package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotSpotCleaningBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ToolBar f29493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RobotMapCleanConfigView f29495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected RobotSettingViewModel f29496d;

    protected ActivityRobotSpotCleaningBinding(Object obj, View view, int i11, ToolBar toolBar, CameraLoadingView cameraLoadingView, RobotMapCleanConfigView robotMapCleanConfigView) {
        super(obj, view, i11);
        this.f29493a = toolBar;
        this.f29494b = cameraLoadingView;
        this.f29495c = robotMapCleanConfigView;
    }

    public abstract void d(@Nullable RobotSettingViewModel robotSettingViewModel);
}
