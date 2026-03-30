package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCustomSoundListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f32541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f32542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f32543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f32544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f32546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32547g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f32548i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f32549k;

    protected FragmentCustomSoundListBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, ConstraintLayout constraintLayout, RecyclerView recyclerView, ToastTipBarView toastTipBarView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f32541a = cameraLoadingView;
        this.f32542b = constraintLayout;
        this.f32543c = recyclerView;
        this.f32544d = toastTipBarView;
        this.f32545e = textView;
        this.f32546f = textView2;
        this.f32547g = textView3;
        this.f32548i = textView4;
        this.f32549k = textView5;
    }
}
