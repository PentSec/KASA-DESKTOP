package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentDialogGetLostBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f32654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f32655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f32656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f32657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected f f32659f;

    protected FragmentDialogGetLostBinding(Object obj, View view, int i11, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f32654a = textView;
        this.f32655b = textView2;
        this.f32656c = textView3;
        this.f32657d = textView4;
        this.f32658e = textView5;
    }

    public abstract void d(@Nullable f fVar);
}
