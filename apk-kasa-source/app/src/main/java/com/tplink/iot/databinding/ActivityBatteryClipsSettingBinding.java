package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamclips.BatteryClipsSettingsViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBatteryClipsSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f25929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f25930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f25931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f25932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f25934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25935g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final SeekBar f25936i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final SeekBar f25937k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f25938o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f25939p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f25940q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected BatteryClipsSettingsViewModel f25941r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25942s;

    protected ActivityBatteryClipsSettingBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, CameraLoadingView cameraLoadingView, NumberPickerView numberPickerView, RelativeLayout relativeLayout, TextView textView2, RelativeLayout relativeLayout2, SeekBar seekBar, SeekBar seekBar2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f25929a = imageView;
        this.f25930b = textView;
        this.f25931c = cameraLoadingView;
        this.f25932d = numberPickerView;
        this.f25933e = relativeLayout;
        this.f25934f = textView2;
        this.f25935g = relativeLayout2;
        this.f25936i = seekBar;
        this.f25937k = seekBar2;
        this.f25938o = textView3;
        this.f25939p = textView4;
        this.f25940q = textView5;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable BatteryClipsSettingsViewModel batteryClipsSettingsViewModel);
}
