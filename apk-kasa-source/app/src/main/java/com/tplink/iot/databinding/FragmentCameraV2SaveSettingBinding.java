package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraSaveSettingViewModel;
import com.tplink.libtpcontrols.TPRippleBackground;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2SaveSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f32239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f32241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPRippleBackground f32242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected CameraSaveSettingViewModel f32244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32245g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f32246i;

    protected FragmentCameraV2SaveSettingBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, TPRippleBackground tPRippleBackground, TextView textView) {
        super(obj, view, i11);
        this.f32239a = imageView;
        this.f32240b = imageView2;
        this.f32241c = imageView3;
        this.f32242d = tPRippleBackground;
        this.f32243e = textView;
    }
}
