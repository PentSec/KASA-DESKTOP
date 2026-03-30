package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTrvSetWindowOpenBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f30390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f30393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f30394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f30395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f30396g;

    protected ActivityTrvSetWindowOpenBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, LinearLayout linearLayout, RelativeLayout relativeLayout, TPSwitchCompat tPSwitchCompat, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f30390a = itemSettingLayout;
        this.f30391b = linearLayout;
        this.f30392c = relativeLayout;
        this.f30393d = tPSwitchCompat;
        this.f30394e = textView;
        this.f30395f = textView2;
        this.f30396g = textView3;
    }
}
