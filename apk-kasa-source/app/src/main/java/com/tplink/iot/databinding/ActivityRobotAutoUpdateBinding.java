package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotAutoUpdateBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CheckBox f28980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f28981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ToolBar f28984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f28986g;

    protected ActivityRobotAutoUpdateBinding(Object obj, View view, int i11, CheckBox checkBox, TextView textView, RelativeLayout relativeLayout, LinearLayout linearLayout, ToolBar toolBar, CameraLoadingView cameraLoadingView, TextView textView2) {
        super(obj, view, i11);
        this.f28980a = checkBox;
        this.f28981b = textView;
        this.f28982c = relativeLayout;
        this.f28983d = linearLayout;
        this.f28984e = toolBar;
        this.f28985f = cameraLoadingView;
        this.f28986g = textView2;
    }
}
