package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaTrvInstallBeforeYouStartBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f33293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f33295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected f f33296e;

    protected FragmentKasaTrvInstallBeforeYouStartBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, ImageView imageView, TextViewPlus textViewPlus2, TextView textView) {
        super(obj, view, i11);
        this.f33292a = textViewPlus;
        this.f33293b = imageView;
        this.f33294c = textViewPlus2;
        this.f33295d = textView;
    }
}
