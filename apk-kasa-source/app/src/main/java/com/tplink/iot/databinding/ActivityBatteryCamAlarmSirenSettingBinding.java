package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBatteryCamAlarmSirenSettingBinding extends ViewDataBinding {

    @NonNull
    public final RelativeLayout A;

    @NonNull
    public final RelativeLayout B;

    @NonNull
    public final RelativeLayout H;

    @NonNull
    public final SeekBar I;

    @NonNull
    public final RelativeLayout L;

    @Bindable
    protected BatteryCamAlarmSettingsViewModel M;

    @Bindable
    protected View.OnClickListener P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f25898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f25899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25902g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f25903i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25904k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f25905o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f25906p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f25907q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f25908r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f25909s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f25910v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f25911w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f25912x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f25913y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f25914z;

    protected ActivityBatteryCamAlarmSirenSettingBinding(Object obj, View view, int i11, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, FrameLayout frameLayout3, FrameLayout frameLayout4, FrameLayout frameLayout5, ImageView imageView3, FrameLayout frameLayout6, ImageView imageView4, ImageView imageView5, ImageView imageView6, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, LottieAnimationView lottieAnimationView3, CameraLoadingView cameraLoadingView, TextView textView, TextView textView2, TextView textView3, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, SeekBar seekBar, RelativeLayout relativeLayout4) {
        super(obj, view, i11);
        this.f25896a = frameLayout;
        this.f25897b = frameLayout2;
        this.f25898c = imageView;
        this.f25899d = imageView2;
        this.f25900e = frameLayout3;
        this.f25901f = frameLayout4;
        this.f25902g = frameLayout5;
        this.f25903i = imageView3;
        this.f25904k = frameLayout6;
        this.f25905o = imageView4;
        this.f25906p = imageView5;
        this.f25907q = imageView6;
        this.f25908r = lottieAnimationView;
        this.f25909s = lottieAnimationView2;
        this.f25910v = lottieAnimationView3;
        this.f25911w = cameraLoadingView;
        this.f25912x = textView;
        this.f25913y = textView2;
        this.f25914z = textView3;
        this.A = relativeLayout;
        this.B = relativeLayout2;
        this.H = relativeLayout3;
        this.I = seekBar;
        this.L = relativeLayout4;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel);
}
