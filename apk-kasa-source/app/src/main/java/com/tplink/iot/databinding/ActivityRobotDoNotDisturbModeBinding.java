package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.setting.viewmodel.RobotDoNotDisturbModeViewModel;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.InnerTimePicker;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotDoNotDisturbModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final InnerTimePicker f29124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final InnerTimePicker f29125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ToolBar f29130g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29131i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f29132k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29133o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29134p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29135q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29136r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected RobotDoNotDisturbModeViewModel f29137s;

    protected ActivityRobotDoNotDisturbModeBinding(Object obj, View view, int i11, InnerTimePicker innerTimePicker, InnerTimePicker innerTimePicker2, LinearLayout linearLayout, ConstraintLayout constraintLayout, LinearLayout linearLayout2, ConstraintLayout constraintLayout2, ToolBar toolBar, CameraLoadingView cameraLoadingView, SwitchCompat switchCompat, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3) {
        super(obj, view, i11);
        this.f29124a = innerTimePicker;
        this.f29125b = innerTimePicker2;
        this.f29126c = linearLayout;
        this.f29127d = constraintLayout;
        this.f29128e = linearLayout2;
        this.f29129f = constraintLayout2;
        this.f29130g = toolBar;
        this.f29131i = cameraLoadingView;
        this.f29132k = switchCompat;
        this.f29133o = appCompatTextView;
        this.f29134p = appCompatTextView2;
        this.f29135q = appCompatTextView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable RobotDoNotDisturbModeViewModel robotDoNotDisturbModeViewModel);
}
