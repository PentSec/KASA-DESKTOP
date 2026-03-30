package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvSetChildProtectionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f27781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27783d;

    protected ActivityKasaTrvSetChildProtectionBinding(Object obj, View view, int i11, RelativeLayout relativeLayout, TPSwitchCompat tPSwitchCompat, TextViewPlus textViewPlus, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f27780a = relativeLayout;
        this.f27781b = tPSwitchCompat;
        this.f27782c = textViewPlus;
        this.f27783d = textViewPlus2;
    }
}
