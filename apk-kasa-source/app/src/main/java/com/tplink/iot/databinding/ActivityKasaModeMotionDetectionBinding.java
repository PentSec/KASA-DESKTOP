package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout;
import com.tplink.iot.viewmodel.ipcamera.play.kasa.KasaModeMotionDetectionViewModel;
import com.tplink.iot.widget.SmoothSeekbar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaModeMotionDetectionBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final CheckBox L;

    @Bindable
    protected KasaModeMotionDetectionViewModel M;

    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f27451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f27452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ViewPortLayout f27454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f27457g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final View f27458i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final Toolbar f27459k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27460o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27461p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final SmoothSeekbar f27462q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final SeekBar f27463r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f27464s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f27465v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f27466w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f27467x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27468y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27469z;

    protected ActivityKasaModeMotionDetectionBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, ViewPortLayout viewPortLayout, LinearLayout linearLayout, LinearLayout linearLayout2, View view2, View view3, Toolbar toolbar, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, SmoothSeekbar smoothSeekbar, SeekBar seekBar, TextView textView, TextView textView2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout2, LinearLayout linearLayout3, TextView textView5, TextView textView6, TextView textView7, TextView textView8, CheckBox checkBox) {
        super(obj, view, i11);
        this.f27451a = imageView;
        this.f27452b = imageView2;
        this.f27453c = constraintLayout;
        this.f27454d = viewPortLayout;
        this.f27455e = linearLayout;
        this.f27456f = linearLayout2;
        this.f27457g = view2;
        this.f27458i = view3;
        this.f27459k = toolbar;
        this.f27460o = relativeLayout;
        this.f27461p = relativeLayout2;
        this.f27462q = smoothSeekbar;
        this.f27463r = seekBar;
        this.f27464s = textView;
        this.f27465v = textView2;
        this.f27466w = textView3;
        this.f27467x = textView4;
        this.f27468y = constraintLayout2;
        this.f27469z = linearLayout3;
        this.A = textView5;
        this.B = textView6;
        this.H = textView7;
        this.I = textView8;
        this.L = checkBox;
    }

    public abstract void d(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch);

    public abstract void e(@Nullable KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel);
}
