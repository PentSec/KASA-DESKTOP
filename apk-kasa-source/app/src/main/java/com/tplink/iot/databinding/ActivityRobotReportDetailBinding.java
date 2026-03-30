package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.setting.viewmodel.RobotReportViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotReportDetailBinding extends ViewDataBinding {

    @NonNull
    public final AppCompatTextView A;

    @NonNull
    public final AppCompatTextView B;

    @Bindable
    protected View.OnClickListener H;

    @Bindable
    protected RobotReportViewModel I;

    @Bindable
    protected Integer L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f29345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29350g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29351i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29352k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29353o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29354p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29355q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29356r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29357s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29358v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29359w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f29360x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29361y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29362z;

    protected ActivityRobotReportDetailBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, ImageView imageView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout2, FrameLayout frameLayout, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, CameraLoadingView cameraLoadingView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6, TextView textView, AppCompatTextView appCompatTextView7, AppCompatTextView appCompatTextView8, AppCompatTextView appCompatTextView9, AppCompatTextView appCompatTextView10) {
        super(obj, view, i11);
        this.f29344a = appCompatImageView;
        this.f29345b = imageView;
        this.f29346c = appCompatImageView2;
        this.f29347d = constraintLayout;
        this.f29348e = linearLayout;
        this.f29349f = constraintLayout2;
        this.f29350g = frameLayout;
        this.f29351i = constraintLayout3;
        this.f29352k = constraintLayout4;
        this.f29353o = cameraLoadingView;
        this.f29354p = appCompatTextView;
        this.f29355q = appCompatTextView2;
        this.f29356r = appCompatTextView3;
        this.f29357s = appCompatTextView4;
        this.f29358v = appCompatTextView5;
        this.f29359w = appCompatTextView6;
        this.f29360x = textView;
        this.f29361y = appCompatTextView7;
        this.f29362z = appCompatTextView8;
        this.A = appCompatTextView9;
        this.B = appCompatTextView10;
    }

    public abstract void d(@Nullable Integer num);

    public abstract void e(@Nullable View.OnClickListener onClickListener);

    public abstract void f(@Nullable RobotReportViewModel robotReportViewModel);
}
