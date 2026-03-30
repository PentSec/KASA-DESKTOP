package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel;
import com.tplink.iot.robot.widget.remotecontrol.ButtonsWithoutDownControlView;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotRemoteControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f29325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ButtonsWithoutDownControlView f29326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f29327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29331g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29332i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29333k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29334o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ToolBar f29335p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29336q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f29337r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29338s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29339v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29340w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29341x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected RobotRemoteControlViewModel f29342y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected Integer f29343z;

    protected ActivityRobotRemoteControlBinding(Object obj, View view, int i11, Button button, ButtonsWithoutDownControlView buttonsWithoutDownControlView, CardView cardView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, ToolBar toolBar, CameraLoadingView cameraLoadingView, SwitchCompat switchCompat, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3) {
        super(obj, view, i11);
        this.f29325a = button;
        this.f29326b = buttonsWithoutDownControlView;
        this.f29327c = cardView;
        this.f29328d = appCompatImageView;
        this.f29329e = appCompatImageView2;
        this.f29330f = appCompatImageView3;
        this.f29331g = appCompatImageView4;
        this.f29332i = frameLayout;
        this.f29333k = frameLayout2;
        this.f29334o = frameLayout3;
        this.f29335p = toolBar;
        this.f29336q = cameraLoadingView;
        this.f29337r = switchCompat;
        this.f29338s = appCompatTextView;
        this.f29339v = appCompatTextView2;
        this.f29340w = appCompatTextView3;
    }

    public abstract void d(@Nullable Integer num);

    public abstract void e(@Nullable View.OnClickListener onClickListener);

    public abstract void f(@Nullable RobotRemoteControlViewModel robotRemoteControlViewModel);
}
