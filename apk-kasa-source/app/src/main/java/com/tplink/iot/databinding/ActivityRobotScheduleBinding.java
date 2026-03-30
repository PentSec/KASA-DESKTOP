package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.ToolBar;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotScheduleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f29394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f29396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ToolBar f29397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29400g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f29401i;

    protected ActivityRobotScheduleBinding(Object obj, View view, int i11, ImageView imageView, ConstraintLayout constraintLayout, PullToRefreshContainer pullToRefreshContainer, ToolBar toolBar, CameraLoadingView cameraLoadingView, RecyclerView recyclerView, AppCompatTextView appCompatTextView, TextView textView) {
        super(obj, view, i11);
        this.f29394a = imageView;
        this.f29395b = constraintLayout;
        this.f29396c = pullToRefreshContainer;
        this.f29397d = toolBar;
        this.f29398e = cameraLoadingView;
        this.f29399f = recyclerView;
        this.f29400g = appCompatTextView;
        this.f29401i = textView;
    }
}
