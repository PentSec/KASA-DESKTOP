package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.MotionDetectionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityMotionRegionSettingBinding extends ViewDataBinding {

    @Nullable
    public final TextView A;

    @Nullable
    public final TextView B;

    @Nullable
    public final Toolbar H;

    @Bindable
    protected MotionDetectionViewModel I;

    @Bindable
    protected View.OnClickListener L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f28349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final View f28350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final View f28351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final FrameLayout f28352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final ImageView f28353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final FrameLayout f28354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final ImageView f28355g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final View f28356i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final View f28357k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final ImageView f28358o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final FrameLayout f28359p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final ImageView f28360q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final RelativeLayout f28361r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final ImageView f28362s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public final ImageView f28363v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final View f28364w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28365x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public final TextView f28366y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final ImageView f28367z;

    protected ActivityMotionRegionSettingBinding(Object obj, View view, int i11, View view2, View view3, View view4, FrameLayout frameLayout, ImageView imageView, FrameLayout frameLayout2, ImageView imageView2, View view5, View view6, ImageView imageView3, FrameLayout frameLayout3, ImageView imageView4, RelativeLayout relativeLayout, ImageView imageView5, ImageView imageView6, View view7, FrameLayout frameLayout4, TextView textView, ImageView imageView7, TextView textView2, TextView textView3, Toolbar toolbar) {
        super(obj, view, i11);
        this.f28349a = view2;
        this.f28350b = view3;
        this.f28351c = view4;
        this.f28352d = frameLayout;
        this.f28353e = imageView;
        this.f28354f = frameLayout2;
        this.f28355g = imageView2;
        this.f28356i = view5;
        this.f28357k = view6;
        this.f28358o = imageView3;
        this.f28359p = frameLayout3;
        this.f28360q = imageView4;
        this.f28361r = relativeLayout;
        this.f28362s = imageView5;
        this.f28363v = imageView6;
        this.f28364w = view7;
        this.f28365x = frameLayout4;
        this.f28366y = textView;
        this.f28367z = imageView7;
        this.A = textView2;
        this.B = textView3;
        this.H = toolbar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable MotionDetectionViewModel motionDetectionViewModel);
}
