package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotVolumeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ToolBar f29502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatSeekBar f29505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected RobotGeneralSettingViewModel f29507g;

    protected ActivityRobotVolumeBinding(Object obj, View view, int i11, ItemSettingLayoutNew itemSettingLayoutNew, ToolBar toolBar, LinearLayout linearLayout, CameraLoadingView cameraLoadingView, AppCompatSeekBar appCompatSeekBar, AppCompatTextView appCompatTextView) {
        super(obj, view, i11);
        this.f29501a = itemSettingLayoutNew;
        this.f29502b = toolBar;
        this.f29503c = linearLayout;
        this.f29504d = cameraLoadingView;
        this.f29505e = appCompatSeekBar;
        this.f29506f = appCompatTextView;
    }

    public abstract void d(@Nullable RobotGeneralSettingViewModel robotGeneralSettingViewModel);
}
