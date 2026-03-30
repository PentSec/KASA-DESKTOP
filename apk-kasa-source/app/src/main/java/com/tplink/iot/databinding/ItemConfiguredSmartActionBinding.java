package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemConfiguredSmartActionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f36273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Guideline f36274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f36276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f36277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f36278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f36279g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f36280i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected SmartInfo f36281k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected SmartActionViewModel f36282o;

    protected ItemConfiguredSmartActionBinding(Object obj, View view, int i11, View view2, Guideline guideline, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, TPSwitchCompat tPSwitchCompat, TextViewPlus textViewPlus, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f36273a = view2;
        this.f36274b = guideline;
        this.f36275c = imageView;
        this.f36276d = imageView2;
        this.f36277e = constraintLayout;
        this.f36278f = tPSwitchCompat;
        this.f36279g = textViewPlus;
        this.f36280i = textViewPlus2;
    }

    public abstract void d(@Nullable SmartActionViewModel smartActionViewModel);

    public abstract void e(@Nullable SmartInfo smartInfo);
}
