package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.setting.viewmodel.RobotCarpetCleaningViewModel;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotCarpetCleaningBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ToolBar f28991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f28994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f28995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected RobotCarpetCleaningViewModel f28996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected Boolean f28997g;

    protected ActivityRobotCarpetCleaningBinding(Object obj, View view, int i11, ToolBar toolBar, CameraLoadingView cameraLoadingView, RecyclerView recyclerView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i11);
        this.f28991a = toolBar;
        this.f28992b = cameraLoadingView;
        this.f28993c = recyclerView;
        this.f28994d = appCompatTextView;
        this.f28995e = appCompatTextView2;
    }

    public abstract void d(@Nullable Boolean bool);

    public abstract void e(@Nullable RobotCarpetCleaningViewModel robotCarpetCleaningViewModel);
}
