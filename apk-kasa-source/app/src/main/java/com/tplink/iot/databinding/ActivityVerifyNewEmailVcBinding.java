package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.tplink.iot.mfa.accountsetting.view.RefreshSendCodeView;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityVerifyNewEmailVcBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppBarLayout f30510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButtonFullScreenWidth f30511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RefreshSendCodeView f30512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CollapsingToolbarLayout f30514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f30515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Toolbar f30516g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f30517i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected Boolean f30518k;

    protected ActivityVerifyNewEmailVcBinding(Object obj, View view, int i11, AppBarLayout appBarLayout, TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth, RefreshSendCodeView refreshSendCodeView, TextView textView, CollapsingToolbarLayout collapsingToolbarLayout, View view2, Toolbar toolbar, TextView textView2) {
        super(obj, view, i11);
        this.f30510a = appBarLayout;
        this.f30511b = tPRefreshableButtonFullScreenWidth;
        this.f30512c = refreshSendCodeView;
        this.f30513d = textView;
        this.f30514e = collapsingToolbarLayout;
        this.f30515f = view2;
        this.f30516g = toolbar;
        this.f30517i = textView2;
    }

    public abstract void d(@Nullable Boolean bool);
}
