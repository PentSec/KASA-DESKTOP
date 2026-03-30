package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorBellRingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDoorBellRingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f26541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f26542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f26543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f26545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f26547g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final Toolbar f26548i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26549k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f26550o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final CheckBox f26552q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f26553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f26554s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26555v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected DoorBellRingViewModel f26556w;

    protected ActivityDoorBellRingBinding(Object obj, View view, int i11, View view2, View view3, View view4, LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2, Toolbar toolbar, LinearLayout linearLayout3, TextView textView3, CameraLoadingView cameraLoadingView, CheckBox checkBox, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f26541a = view2;
        this.f26542b = view3;
        this.f26543c = view4;
        this.f26544d = linearLayout;
        this.f26545e = textView;
        this.f26546f = linearLayout2;
        this.f26547g = textView2;
        this.f26548i = toolbar;
        this.f26549k = linearLayout3;
        this.f26550o = textView3;
        this.f26551p = cameraLoadingView;
        this.f26552q = checkBox;
        this.f26553r = textView4;
        this.f26554s = textView5;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable DoorBellRingViewModel doorBellRingViewModel);
}
