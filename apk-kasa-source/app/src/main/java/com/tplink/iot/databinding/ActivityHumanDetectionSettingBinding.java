package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityHumanDetectionSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NoninteractiveCheckBox f27133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f27134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f27135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final SmoothSeekbar f27137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f27138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected AIDetectionViewModel f27139g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27140i;

    protected ActivityHumanDetectionSettingBinding(Object obj, View view, int i11, NoninteractiveCheckBox noninteractiveCheckBox, ImageView imageView, CameraLoadingView cameraLoadingView, RelativeLayout relativeLayout, SmoothSeekbar smoothSeekbar, TextView textView) {
        super(obj, view, i11);
        this.f27133a = noninteractiveCheckBox;
        this.f27134b = imageView;
        this.f27135c = cameraLoadingView;
        this.f27136d = relativeLayout;
        this.f27137e = smoothSeekbar;
        this.f27138f = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable AIDetectionViewModel aIDetectionViewModel);
}
