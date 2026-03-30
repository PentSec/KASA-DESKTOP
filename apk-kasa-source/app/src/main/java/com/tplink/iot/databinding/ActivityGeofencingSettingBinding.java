package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityGeofencingSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f26957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f26959c;

    protected ActivityGeofencingSettingBinding(Object obj, View view, int i11, SwitchCompat switchCompat, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i11);
        this.f26957a = switchCompat;
        this.f26958b = linearLayout;
        this.f26959c = textView;
    }
}
