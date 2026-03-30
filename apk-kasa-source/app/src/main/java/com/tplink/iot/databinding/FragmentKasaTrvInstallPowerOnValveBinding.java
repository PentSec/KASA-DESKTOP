package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaTrvInstallPowerOnValveBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f33324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected f f33326d;

    protected FragmentKasaTrvInstallPowerOnValveBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, ImageView imageView, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f33323a = textViewPlus;
        this.f33324b = imageView;
        this.f33325c = textViewPlus2;
    }
}
