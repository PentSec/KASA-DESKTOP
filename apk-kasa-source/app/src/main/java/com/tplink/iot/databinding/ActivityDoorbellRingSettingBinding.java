package com.tplink.iot.databinding;

import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorBellRingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDoorbellRingSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f26627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Toolbar f26629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f26630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f26631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f26632g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f26633i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f26634k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f26635o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final SeekBar f26636p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected DoorBellRingViewModel f26637q;

    protected ActivityDoorbellRingSettingBinding(Object obj, View view, int i11, ConstraintLayout constraintLayout, TextView textView, CameraLoadingView cameraLoadingView, Toolbar toolbar, RecyclerView recyclerView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, SeekBar seekBar) {
        super(obj, view, i11);
        this.f26626a = constraintLayout;
        this.f26627b = textView;
        this.f26628c = cameraLoadingView;
        this.f26629d = toolbar;
        this.f26630e = recyclerView;
        this.f26631f = textView2;
        this.f26632g = textView3;
        this.f26633i = textView4;
        this.f26634k = textView5;
        this.f26635o = textView6;
        this.f26636p = seekBar;
    }

    public abstract void d(@Nullable DoorBellRingViewModel doorBellRingViewModel);
}
