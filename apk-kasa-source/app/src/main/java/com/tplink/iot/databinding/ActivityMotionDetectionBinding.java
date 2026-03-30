package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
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
import com.tplink.iot.viewmodel.ipcamera.setting.MotionDetectionViewModel;
import com.tplink.iot.widget.SmoothSeekbar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityMotionDetectionBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout A;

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
    public final CheckBox P;

    @Bindable
    protected MotionDetectionViewModel Q;

    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f28329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f28333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f28334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f28335g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final Toolbar f28336i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f28337k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28338o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28339p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final SmoothSeekbar f28340q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final SeekBar f28341r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f28342s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f28343v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f28344w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f28345x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28346y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final ImageView f28347z;

    protected ActivityMotionDetectionBinding(Object obj, View view, int i11, ImageView imageView, ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, View view2, View view3, View view4, Toolbar toolbar, TextView textView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, SmoothSeekbar smoothSeekbar, SeekBar seekBar, TextView textView2, TextView textView3, TextView textView4, TextView textView5, FrameLayout frameLayout, ImageView imageView2, LinearLayout linearLayout3, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, CheckBox checkBox) {
        super(obj, view, i11);
        this.f28329a = imageView;
        this.f28330b = constraintLayout;
        this.f28331c = linearLayout;
        this.f28332d = linearLayout2;
        this.f28333e = view2;
        this.f28334f = view3;
        this.f28335g = view4;
        this.f28336i = toolbar;
        this.f28337k = textView;
        this.f28338o = relativeLayout;
        this.f28339p = relativeLayout2;
        this.f28340q = smoothSeekbar;
        this.f28341r = seekBar;
        this.f28342s = textView2;
        this.f28343v = textView3;
        this.f28344w = textView4;
        this.f28345x = textView5;
        this.f28346y = frameLayout;
        this.f28347z = imageView2;
        this.A = linearLayout3;
        this.B = textView6;
        this.H = textView7;
        this.I = textView8;
        this.L = textView9;
        this.M = textView10;
        this.P = checkBox;
    }

    public abstract void d(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch);

    public abstract void e(@Nullable MotionDetectionViewModel motionDetectionViewModel);
}
