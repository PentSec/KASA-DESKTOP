package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.tplink.iot.mfa.accountsetting.view.RefreshSendCodeView;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityVerifyLoginCodeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppBarLayout f30491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RefreshSendCodeView f30493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButtonFullScreenWidth f30494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CollapsingToolbarLayout f30495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f30496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f30497g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final Toolbar f30498i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f30499k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f30500o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f30501p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f30502q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f30503r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected Boolean f30504s;

    protected ActivityVerifyLoginCodeBinding(Object obj, View view, int i11, AppBarLayout appBarLayout, LinearLayout linearLayout, RefreshSendCodeView refreshSendCodeView, TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth, CollapsingToolbarLayout collapsingToolbarLayout, View view2, NestedScrollView nestedScrollView, Toolbar toolbar, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f30491a = appBarLayout;
        this.f30492b = linearLayout;
        this.f30493c = refreshSendCodeView;
        this.f30494d = tPRefreshableButtonFullScreenWidth;
        this.f30495e = collapsingToolbarLayout;
        this.f30496f = view2;
        this.f30497g = nestedScrollView;
        this.f30498i = toolbar;
        this.f30499k = textView;
        this.f30500o = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable View.OnClickListener onClickListener);

    public abstract void f(@Nullable Boolean bool);

    public abstract void h(@Nullable View.OnClickListener onClickListener);
}
