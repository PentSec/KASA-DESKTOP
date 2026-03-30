package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightScheduleStatusViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityFloodlightScheduleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f26864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected FloodLightScheduleStatusViewModel f26865f;

    protected ActivityFloodlightScheduleBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, CameraLoadingView cameraLoadingView, LinearLayout linearLayout, LinearLayout linearLayout2, TPSwitchCompat tPSwitchCompat) {
        super(obj, view, i11);
        this.f26860a = itemSettingLayout;
        this.f26861b = cameraLoadingView;
        this.f26862c = linearLayout;
        this.f26863d = linearLayout2;
        this.f26864e = tPSwitchCompat;
    }

    public abstract void d(@Nullable FloodLightScheduleStatusViewModel floodLightScheduleStatusViewModel);
}
