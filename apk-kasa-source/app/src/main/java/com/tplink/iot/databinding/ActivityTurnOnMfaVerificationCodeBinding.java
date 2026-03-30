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
public abstract class ActivityTurnOnMfaVerificationCodeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppBarLayout f30412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButtonFullScreenWidth f30413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RefreshSendCodeView f30414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CollapsingToolbarLayout f30416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f30417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Toolbar f30418g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f30419i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected Boolean f30420k;

    protected ActivityTurnOnMfaVerificationCodeBinding(Object obj, View view, int i11, AppBarLayout appBarLayout, TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth, RefreshSendCodeView refreshSendCodeView, TextView textView, CollapsingToolbarLayout collapsingToolbarLayout, View view2, Toolbar toolbar, TextView textView2) {
        super(obj, view, i11);
        this.f30412a = appBarLayout;
        this.f30413b = tPRefreshableButtonFullScreenWidth;
        this.f30414c = refreshSendCodeView;
        this.f30415d = textView;
        this.f30416e = collapsingToolbarLayout;
        this.f30417f = view2;
        this.f30418g = toolbar;
        this.f30419i = textView2;
    }

    public abstract void d(@Nullable Boolean bool);
}
