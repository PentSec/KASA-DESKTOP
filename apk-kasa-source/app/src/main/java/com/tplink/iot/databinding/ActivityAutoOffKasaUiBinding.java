package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicefeature.autooff.AutoOffViewModel;
import com.tplink.libbaseui.base.widget.HourMinPickerView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAutoOffKasaUiBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f25642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final HourMinPickerView f25643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f25644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f25645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f25646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f25647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected AutoOffViewModel f25648g;

    protected ActivityAutoOffKasaUiBinding(Object obj, View view, int i11, TextView textView, HourMinPickerView hourMinPickerView, TPSwitchCompat tPSwitchCompat, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f25642a = textView;
        this.f25643b = hourMinPickerView;
        this.f25644c = tPSwitchCompat;
        this.f25645d = textView2;
        this.f25646e = textView3;
        this.f25647f = textView4;
    }

    public abstract void d(@Nullable AutoOffViewModel autoOffViewModel);
}
