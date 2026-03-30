package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoTriggerViewModel;
import com.tplink.iot.widget.BrightnessWhiteSeekBar;
import com.tplink.iot.widget.FloodLightDetectionRangeView;
import com.tplink.iot.widget.viewgroup.AutoWrapLayout;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityFlAutoTriggerSettingBinding extends ViewDataBinding {

    @NonNull
    public final RelativeLayout A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    @NonNull
    public final TextView W;

    @NonNull
    public final TextView X;

    @NonNull
    public final View Y;

    @Bindable
    protected View.OnClickListener Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Group f26784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FloodLightDetectionRangeView f26786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f26787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f26788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f26789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f26790g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f26791i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final AutoWrapLayout f26792k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26793o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f26794p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Bindable
    protected FloodLightAutoTriggerViewModel f26795p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final BrightnessWhiteSeekBar f26796q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final Group f26797r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f26798s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TabLayout f26799v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f26800w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f26801x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26802y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26803z;

    protected ActivityFlAutoTriggerSettingBinding(Object obj, View view, int i11, Group group, ConstraintLayout constraintLayout, FloodLightDetectionRangeView floodLightDetectionRangeView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, AutoWrapLayout autoWrapLayout, CameraLoadingView cameraLoadingView, ImageView imageView6, BrightnessWhiteSeekBar brightnessWhiteSeekBar, Group group2, TPSwitchCompat tPSwitchCompat, TabLayout tabLayout, TextView textView, TextView textView2, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, View view2) {
        super(obj, view, i11);
        this.f26784a = group;
        this.f26785b = constraintLayout;
        this.f26786c = floodLightDetectionRangeView;
        this.f26787d = imageView;
        this.f26788e = imageView2;
        this.f26789f = imageView3;
        this.f26790g = imageView4;
        this.f26791i = imageView5;
        this.f26792k = autoWrapLayout;
        this.f26793o = cameraLoadingView;
        this.f26794p = imageView6;
        this.f26796q = brightnessWhiteSeekBar;
        this.f26797r = group2;
        this.f26798s = tPSwitchCompat;
        this.f26799v = tabLayout;
        this.f26800w = textView;
        this.f26801x = textView2;
        this.f26802y = relativeLayout;
        this.f26803z = relativeLayout2;
        this.A = relativeLayout3;
        this.B = textView3;
        this.H = textView4;
        this.I = textView5;
        this.L = textView6;
        this.M = textView7;
        this.P = textView8;
        this.Q = textView9;
        this.W = textView10;
        this.X = textView11;
        this.Y = view2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel);
}
