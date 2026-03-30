package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.ToolBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotFirmwareUpdateBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ToolBar f29165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ActivityIotFirmwareLoadingBinding f29166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ActivityIotFirmwareDownloadAndInstallMultiStatusBinding f29167c;

    protected ActivityRobotFirmwareUpdateBinding(Object obj, View view, int i11, ToolBar toolBar, ActivityIotFirmwareLoadingBinding activityIotFirmwareLoadingBinding, ActivityIotFirmwareDownloadAndInstallMultiStatusBinding activityIotFirmwareDownloadAndInstallMultiStatusBinding) {
        super(obj, view, i11);
        this.f29165a = toolBar;
        this.f29166b = activityIotFirmwareLoadingBinding;
        this.f29167c = activityIotFirmwareDownloadAndInstallMultiStatusBinding;
    }
}
