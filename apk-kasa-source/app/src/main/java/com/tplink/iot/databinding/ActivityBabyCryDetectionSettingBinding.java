package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBabyCryDetectionSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f25692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final NoninteractiveCheckBox f25693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f25694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f25695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final SeekBar f25696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f25697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f25698g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f25699i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected AIDetectionViewModel f25700k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25701o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch f25702p;

    protected ActivityBabyCryDetectionSettingBinding(Object obj, View view, int i11, TextView textView, NoninteractiveCheckBox noninteractiveCheckBox, ImageView imageView, CameraLoadingView cameraLoadingView, SeekBar seekBar, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f25692a = textView;
        this.f25693b = noninteractiveCheckBox;
        this.f25694c = imageView;
        this.f25695d = cameraLoadingView;
        this.f25696e = seekBar;
        this.f25697f = textView2;
        this.f25698g = textView3;
        this.f25699i = textView4;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch);

    public abstract void f(@Nullable AIDetectionViewModel aIDetectionViewModel);
}
