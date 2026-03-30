package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotLanguageBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ToolBar f29204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected RobotGeneralSettingViewModel f29207d;

    protected ActivityRobotLanguageBinding(Object obj, View view, int i11, ToolBar toolBar, CameraLoadingView cameraLoadingView, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f29204a = toolBar;
        this.f29205b = cameraLoadingView;
        this.f29206c = recyclerView;
    }
}
