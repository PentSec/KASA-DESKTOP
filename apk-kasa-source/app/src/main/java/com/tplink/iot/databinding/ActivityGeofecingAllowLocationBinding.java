package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.svg.AppSVGImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityGeofecingAllowLocationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f26916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f26917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f26918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f26919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f26920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f26921f;

    protected ActivityGeofecingAllowLocationBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, ImageView imageView, AppSVGImageView appSVGImageView, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f26916a = textViewPlus;
        this.f26917b = imageView;
        this.f26918c = appSVGImageView;
        this.f26919d = textViewPlus2;
        this.f26920e = textViewPlus3;
        this.f26921f = viewStubProxy;
    }
}
