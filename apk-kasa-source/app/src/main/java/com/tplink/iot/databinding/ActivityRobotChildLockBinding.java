package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotChildLockBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ToolBar f29005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f29007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29008g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29009i;

    protected ActivityRobotChildLockBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, LinearLayout linearLayout, FrameLayout frameLayout, ToolBar toolBar, CameraLoadingView cameraLoadingView, SwitchCompat switchCompat, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i11);
        this.f29002a = appCompatImageView;
        this.f29003b = linearLayout;
        this.f29004c = frameLayout;
        this.f29005d = toolBar;
        this.f29006e = cameraLoadingView;
        this.f29007f = switchCompat;
        this.f29008g = appCompatTextView;
        this.f29009i = appCompatTextView2;
    }
}
