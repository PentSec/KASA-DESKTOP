package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityManageTrustedDevicesBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppBarLayout f28189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButtonFullScreenWidth f28190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f28191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CollapsingToolbarLayout f28193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Toolbar f28194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f28195g;

    protected ActivityManageTrustedDevicesBinding(Object obj, View view, int i11, AppBarLayout appBarLayout, TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth, TextView textView, RecyclerView recyclerView, CollapsingToolbarLayout collapsingToolbarLayout, Toolbar toolbar, TextView textView2) {
        super(obj, view, i11);
        this.f28189a = appBarLayout;
        this.f28190b = tPRefreshableButtonFullScreenWidth;
        this.f28191c = textView;
        this.f28192d = recyclerView;
        this.f28193e = collapsingToolbarLayout;
        this.f28194f = toolbar;
        this.f28195g = textView2;
    }
}
