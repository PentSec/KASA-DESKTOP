package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel;
import com.tplink.iot.robot.widget.RobotScheduleCleanSettingView;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotScheduleCleaningPreferencesBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ToolBar f29406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RobotScheduleCleanSettingView f29408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected RobotScheduleViewModel f29409d;

    protected ActivityRobotScheduleCleaningPreferencesBinding(Object obj, View view, int i11, ToolBar toolBar, CameraLoadingView cameraLoadingView, RobotScheduleCleanSettingView robotScheduleCleanSettingView) {
        super(obj, view, i11);
        this.f29406a = toolBar;
        this.f29407b = cameraLoadingView;
        this.f29408c = robotScheduleCleanSettingView;
    }
}
