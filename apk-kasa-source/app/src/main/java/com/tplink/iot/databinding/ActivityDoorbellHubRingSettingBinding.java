package com.tplink.iot.databinding;

import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorBellRingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDoorbellHubRingSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f26611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Toolbar f26613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f26614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f26615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f26616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f26617g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f26618i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f26619k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final SeekBar f26620o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected DoorBellRingViewModel f26621p;

    protected ActivityDoorbellHubRingSettingBinding(Object obj, View view, int i11, TextView textView, CameraLoadingView cameraLoadingView, Toolbar toolbar, RecyclerView recyclerView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, SeekBar seekBar) {
        super(obj, view, i11);
        this.f26611a = textView;
        this.f26612b = cameraLoadingView;
        this.f26613c = toolbar;
        this.f26614d = recyclerView;
        this.f26615e = textView2;
        this.f26616f = textView3;
        this.f26617g = textView4;
        this.f26618i = textView5;
        this.f26619k = textView6;
        this.f26620o = seekBar;
    }

    public abstract void d(@Nullable DoorBellRingViewModel doorBellRingViewModel);
}
