package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTrvSetChildProtectionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f30324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30326d;

    protected ActivityTrvSetChildProtectionBinding(Object obj, View view, int i11, RelativeLayout relativeLayout, TPSwitchCompat tPSwitchCompat, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f30323a = relativeLayout;
        this.f30324b = tPSwitchCompat;
        this.f30325c = textView;
        this.f30326d = textView2;
    }
}
