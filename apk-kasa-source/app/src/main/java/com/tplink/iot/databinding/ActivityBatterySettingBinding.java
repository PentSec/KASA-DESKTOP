package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.setting.battery.CircularProgressView;
import com.tplink.iot.viewmodel.ipcamera.setting.battery.BatterySettingsViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBatterySettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f25966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f25967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f25968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f25969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f25970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25972g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f25973i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f25974k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected BatterySettingsViewModel f25975o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25976p;

    protected ActivityBatterySettingBinding(Object obj, View view, int i11, TextView textView, TextView textView2, CircularProgressView circularProgressView, ImageView imageView, CameraLoadingView cameraLoadingView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TPSwitchCompat tPSwitchCompat, TextView textView3) {
        super(obj, view, i11);
        this.f25966a = textView;
        this.f25967b = textView2;
        this.f25968c = circularProgressView;
        this.f25969d = imageView;
        this.f25970e = cameraLoadingView;
        this.f25971f = relativeLayout;
        this.f25972g = relativeLayout2;
        this.f25973i = tPSwitchCompat;
        this.f25974k = textView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable BatterySettingsViewModel batterySettingsViewModel);
}
