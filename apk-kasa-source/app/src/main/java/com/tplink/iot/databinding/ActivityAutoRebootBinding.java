package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.AutoRebootSettingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAutoRebootBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CheckBox f25654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f25657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f25658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f25659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected AutoRebootSettingViewModel f25660g;

    protected ActivityAutoRebootBinding(Object obj, View view, int i11, CheckBox checkBox, RelativeLayout relativeLayout, LinearLayout linearLayout, CameraLoadingView cameraLoadingView, TextView textView, NumberPickerView numberPickerView) {
        super(obj, view, i11);
        this.f25654a = checkBox;
        this.f25655b = relativeLayout;
        this.f25656c = linearLayout;
        this.f25657d = cameraLoadingView;
        this.f25658e = textView;
        this.f25659f = numberPickerView;
    }

    public abstract void d(@Nullable AutoRebootSettingViewModel autoRebootSettingViewModel);
}
