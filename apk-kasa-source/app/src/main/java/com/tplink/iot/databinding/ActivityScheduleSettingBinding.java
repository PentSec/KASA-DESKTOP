package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.iot.view.ipcamera.setting.RecordCustomSettingView;
import com.tplink.iot.viewmodel.ipcamera.setting.RecordPlanViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityScheduleSettingBinding extends ViewDataBinding {

    @Bindable
    protected RadioGroup.OnCheckedChangeListener A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f29583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatRadioButton f29584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatRadioButton f29585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f29587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f29588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f29589g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f29590i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f29591k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RecordCustomSettingView f29592o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29593p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29594q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29595r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final RadioGroup f29596s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29597v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final Toolbar f29598w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final AppBarLayout f29599x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected RecordPlanViewModel f29600y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29601z;

    protected ActivityScheduleSettingBinding(Object obj, View view, int i11, TextView textView, AppCompatRadioButton appCompatRadioButton, AppCompatRadioButton appCompatRadioButton2, CameraLoadingView cameraLoadingView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, RecordCustomSettingView recordCustomSettingView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, RadioGroup radioGroup, AppCompatImageView appCompatImageView, Toolbar toolbar, AppBarLayout appBarLayout) {
        super(obj, view, i11);
        this.f29583a = textView;
        this.f29584b = appCompatRadioButton;
        this.f29585c = appCompatRadioButton2;
        this.f29586d = cameraLoadingView;
        this.f29587e = textView2;
        this.f29588f = textView3;
        this.f29589g = textView4;
        this.f29590i = textView5;
        this.f29591k = textView6;
        this.f29592o = recordCustomSettingView;
        this.f29593p = linearLayout;
        this.f29594q = linearLayout2;
        this.f29595r = linearLayout3;
        this.f29596s = radioGroup;
        this.f29597v = appCompatImageView;
        this.f29598w = toolbar;
        this.f29599x = appBarLayout;
    }

    public abstract void d(@Nullable RadioGroup.OnCheckedChangeListener onCheckedChangeListener);

    public abstract void e(@Nullable View.OnClickListener onClickListener);

    public abstract void f(@Nullable RecordPlanViewModel recordPlanViewModel);
}
