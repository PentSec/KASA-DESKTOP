package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBatteryCamAlarmTypeSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f25916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f25918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f25920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f25921g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected BatteryCamAlarmSettingsViewModel f25922i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25923k;

    protected ActivityBatteryCamAlarmTypeSettingBinding(Object obj, View view, int i11, RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2, ImageView imageView2, RelativeLayout relativeLayout3, ImageView imageView3, CameraLoadingView cameraLoadingView) {
        super(obj, view, i11);
        this.f25915a = relativeLayout;
        this.f25916b = imageView;
        this.f25917c = relativeLayout2;
        this.f25918d = imageView2;
        this.f25919e = relativeLayout3;
        this.f25920f = imageView3;
        this.f25921g = cameraLoadingView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel);
}
