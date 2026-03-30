package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.iot.view.ipcamera.setting.RecordCustomSettingView;
import com.tplink.iot.viewmodel.ipcamera.setting.AreaIntrusionScheduleViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityIntrusionScheduleSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f27146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f27147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f27148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f27149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f27150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f27151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RecordCustomSettingView f27152g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27153i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27154k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27155o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f27156p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final Toolbar f27157q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final AppBarLayout f27158r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected AreaIntrusionScheduleViewModel f27159s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27160v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected RadioGroup.OnCheckedChangeListener f27161w;

    protected ActivityIntrusionScheduleSettingBinding(Object obj, View view, int i11, TextView textView, CameraLoadingView cameraLoadingView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, RecordCustomSettingView recordCustomSettingView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, AppCompatImageView appCompatImageView, Toolbar toolbar, AppBarLayout appBarLayout) {
        super(obj, view, i11);
        this.f27146a = textView;
        this.f27147b = cameraLoadingView;
        this.f27148c = textView2;
        this.f27149d = textView3;
        this.f27150e = textView4;
        this.f27151f = textView5;
        this.f27152g = recordCustomSettingView;
        this.f27153i = linearLayout;
        this.f27154k = linearLayout2;
        this.f27155o = linearLayout3;
        this.f27156p = appCompatImageView;
        this.f27157q = toolbar;
        this.f27158r = appBarLayout;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable AreaIntrusionScheduleViewModel areaIntrusionScheduleViewModel);
}
