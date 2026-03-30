package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.OsdViewModel;
import com.tplink.iot.widget.ErrorBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityOsdNewIpcBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ErrorBar f28608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f28609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CheckBox f28610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CheckBox f28611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final CheckBox f28612g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f28613i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final Toolbar f28614k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f28615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected OsdViewModel f28616p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28617q;

    protected ActivityOsdNewIpcBinding(Object obj, View view, int i11, ConstraintLayout constraintLayout, CameraLoadingView cameraLoadingView, ErrorBar errorBar, TextView textView, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, TextView textView2, Toolbar toolbar, TextView textView3) {
        super(obj, view, i11);
        this.f28606a = constraintLayout;
        this.f28607b = cameraLoadingView;
        this.f28608c = errorBar;
        this.f28609d = textView;
        this.f28610e = checkBox;
        this.f28611f = checkBox2;
        this.f28612g = checkBox3;
        this.f28613i = textView2;
        this.f28614k = toolbar;
        this.f28615o = textView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable OsdViewModel osdViewModel);
}
