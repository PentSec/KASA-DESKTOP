package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.setting.ScheduleView;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorBellRingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDoorbellHubRingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f26592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CheckBox f26594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f26595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f26596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f26597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f26598g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26599i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26600k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26601o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final Toolbar f26602p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ScheduleView f26603q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f26604r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f26605s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f26606v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26607w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected DoorBellRingViewModel f26608x;

    protected ActivityDoorbellHubRingBinding(Object obj, View view, int i11, View view2, LinearLayout linearLayout, CheckBox checkBox, TextView textView, TextView textView2, TextView textView3, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, CameraLoadingView cameraLoadingView, Toolbar toolbar, ScheduleView scheduleView, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i11);
        this.f26592a = view2;
        this.f26593b = linearLayout;
        this.f26594c = checkBox;
        this.f26595d = textView;
        this.f26596e = textView2;
        this.f26597f = textView3;
        this.f26598g = imageView;
        this.f26599i = linearLayout2;
        this.f26600k = linearLayout3;
        this.f26601o = cameraLoadingView;
        this.f26602p = toolbar;
        this.f26603q = scheduleView;
        this.f26604r = textView4;
        this.f26605s = textView5;
        this.f26606v = textView6;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
