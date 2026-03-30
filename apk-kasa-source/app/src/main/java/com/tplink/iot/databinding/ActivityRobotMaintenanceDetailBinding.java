package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.setting.model.Maintenance;
import com.tplink.iot.robot.setting.viewmodel.RobotMaintenanceViewModel;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotMaintenanceDetailBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29252g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29253i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29254k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ToolBar f29255o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29256p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ProgressBar f29257q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29258r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29259s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected Maintenance f29260v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected Integer f29261w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected Boolean f29262x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected RobotMaintenanceViewModel f29263y;

    protected ActivityRobotMaintenanceDetailBinding(Object obj, View view, int i11, ItemSettingLayoutNew itemSettingLayoutNew, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, ConstraintLayout constraintLayout, FrameLayout frameLayout, LinearLayout linearLayout, ToolBar toolBar, CameraLoadingView cameraLoadingView, ProgressBar progressBar, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6) {
        super(obj, view, i11);
        this.f29246a = itemSettingLayoutNew;
        this.f29247b = appCompatImageView;
        this.f29248c = appCompatTextView;
        this.f29249d = appCompatTextView2;
        this.f29250e = appCompatTextView3;
        this.f29251f = appCompatTextView4;
        this.f29252g = constraintLayout;
        this.f29253i = frameLayout;
        this.f29254k = linearLayout;
        this.f29255o = toolBar;
        this.f29256p = cameraLoadingView;
        this.f29257q = progressBar;
        this.f29258r = appCompatTextView5;
        this.f29259s = appCompatTextView6;
    }

    public abstract void d(@Nullable Maintenance maintenance);

    public abstract void e(@Nullable Integer num);

    public abstract void f(@Nullable Boolean bool);

    public abstract void h(@Nullable RobotMaintenanceViewModel robotMaintenanceViewModel);
}
