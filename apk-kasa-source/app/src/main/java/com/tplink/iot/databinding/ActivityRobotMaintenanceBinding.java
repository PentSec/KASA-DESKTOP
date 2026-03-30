package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.setting.viewmodel.RobotMaintenanceViewModel;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotMaintenanceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemRobotMaintenanceBinding f29231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemRobotMaintenanceBinding f29232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemRobotMaintenanceBinding f29233g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemRobotMaintenanceBinding f29234i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemRobotMaintenanceBinding f29235k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ItemRobotMaintenanceBinding f29236o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ItemRobotMaintenanceBinding f29237p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29238q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ToolBar f29239r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29240s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29241v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29242w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected RobotMaintenanceViewModel f29243x;

    protected ActivityRobotMaintenanceBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, ItemRobotMaintenanceBinding itemRobotMaintenanceBinding, ItemRobotMaintenanceBinding itemRobotMaintenanceBinding2, ItemRobotMaintenanceBinding itemRobotMaintenanceBinding3, ItemRobotMaintenanceBinding itemRobotMaintenanceBinding4, ItemRobotMaintenanceBinding itemRobotMaintenanceBinding5, ItemRobotMaintenanceBinding itemRobotMaintenanceBinding6, ItemRobotMaintenanceBinding itemRobotMaintenanceBinding7, LinearLayout linearLayout4, ToolBar toolBar, CameraLoadingView cameraLoadingView, AppCompatTextView appCompatTextView) {
        super(obj, view, i11);
        this.f29227a = appCompatImageView;
        this.f29228b = linearLayout;
        this.f29229c = linearLayout2;
        this.f29230d = linearLayout3;
        this.f29231e = itemRobotMaintenanceBinding;
        this.f29232f = itemRobotMaintenanceBinding2;
        this.f29233g = itemRobotMaintenanceBinding3;
        this.f29234i = itemRobotMaintenanceBinding4;
        this.f29235k = itemRobotMaintenanceBinding5;
        this.f29236o = itemRobotMaintenanceBinding6;
        this.f29237p = itemRobotMaintenanceBinding7;
        this.f29238q = linearLayout4;
        this.f29239r = toolBar;
        this.f29240s = cameraLoadingView;
        this.f29241v = appCompatTextView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable RobotMaintenanceViewModel robotMaintenanceViewModel);
}
