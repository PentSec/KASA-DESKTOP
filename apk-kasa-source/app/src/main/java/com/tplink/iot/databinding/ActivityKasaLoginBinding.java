package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaLoginBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f27418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f27419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TitleBarView f27421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27422e;

    protected ActivityKasaLoginBinding(Object obj, View view, int i11, View view2, View view3, TextViewPlus textViewPlus, TitleBarView titleBarView, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f27418a = view2;
        this.f27419b = view3;
        this.f27420c = textViewPlus;
        this.f27421d = titleBarView;
        this.f27422e = textViewPlus2;
    }
}
