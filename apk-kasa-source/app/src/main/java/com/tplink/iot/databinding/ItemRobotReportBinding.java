package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotReportBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f36642g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f36643i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f36644k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f36645o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f36646p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final View f36647q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final View f36648r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected Boolean f36649s;

    protected ItemRobotReportBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, AppCompatImageView appCompatImageView5, AppCompatImageView appCompatImageView6, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, View view2, View view3) {
        super(obj, view, i11);
        this.f36636a = appCompatImageView;
        this.f36637b = appCompatImageView2;
        this.f36638c = appCompatImageView3;
        this.f36639d = appCompatImageView4;
        this.f36640e = appCompatImageView5;
        this.f36641f = appCompatImageView6;
        this.f36642g = appCompatTextView;
        this.f36643i = appCompatTextView2;
        this.f36644k = appCompatTextView3;
        this.f36645o = appCompatTextView4;
        this.f36646p = appCompatTextView5;
        this.f36647q = view2;
        this.f36648r = view3;
    }

    public abstract void d(@Nullable Boolean bool);
}
