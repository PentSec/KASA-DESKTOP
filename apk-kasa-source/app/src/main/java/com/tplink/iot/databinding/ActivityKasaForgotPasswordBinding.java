package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaForgotPasswordBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f27270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TitleBarView f27272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27273d;

    protected ActivityKasaForgotPasswordBinding(Object obj, View view, int i11, View view2, TextViewPlus textViewPlus, TitleBarView titleBarView, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f27270a = view2;
        this.f27271b = textViewPlus;
        this.f27272c = titleBarView;
        this.f27273d = textViewPlus2;
    }
}
