package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBatteryCamAlarmDurationSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f25847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f25849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f25851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25852g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f25853i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f25854k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f25855o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f25856p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f25857q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f25858r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected BatteryCamAlarmSettingsViewModel f25859s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25860v;

    protected ActivityBatteryCamAlarmDurationSettingBinding(Object obj, View view, int i11, RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2, ImageView imageView2, RelativeLayout relativeLayout3, ImageView imageView3, RelativeLayout relativeLayout4, ImageView imageView4, CameraLoadingView cameraLoadingView, NumberPickerView numberPickerView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f25846a = relativeLayout;
        this.f25847b = imageView;
        this.f25848c = relativeLayout2;
        this.f25849d = imageView2;
        this.f25850e = relativeLayout3;
        this.f25851f = imageView3;
        this.f25852g = relativeLayout4;
        this.f25853i = imageView4;
        this.f25854k = cameraLoadingView;
        this.f25855o = numberPickerView;
        this.f25856p = textView;
        this.f25857q = textView2;
        this.f25858r = textView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel);
}
