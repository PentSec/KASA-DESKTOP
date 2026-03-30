package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.dailysummary.viewmodel.DailySummaryViewModel;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDailySummaryBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    @Bindable
    protected DailySummaryViewModel W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f26273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f26274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f26275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f26276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f26277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f26278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f26279g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f26280i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final CardView f26281k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final Barrier f26282o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f26283p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f26284q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f26285r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f26286s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26287v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26288w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final RecyclerView f26289x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TPSmartRefreshLayout f26290y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26291z;

    protected ActivityDailySummaryBinding(Object obj, View view, int i11, TextView textView, TextView textView2, TextView textView3, ImageView imageView, ImageView imageView2, TextView textView4, ImageView imageView3, ImageView imageView4, CardView cardView, Barrier barrier, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RecyclerView recyclerView, TPSmartRefreshLayout tPSmartRefreshLayout, ConstraintLayout constraintLayout3, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12) {
        super(obj, view, i11);
        this.f26273a = textView;
        this.f26274b = textView2;
        this.f26275c = textView3;
        this.f26276d = imageView;
        this.f26277e = imageView2;
        this.f26278f = textView4;
        this.f26279g = imageView3;
        this.f26280i = imageView4;
        this.f26281k = cardView;
        this.f26282o = barrier;
        this.f26283p = imageView5;
        this.f26284q = imageView6;
        this.f26285r = imageView7;
        this.f26286s = imageView8;
        this.f26287v = constraintLayout;
        this.f26288w = constraintLayout2;
        this.f26289x = recyclerView;
        this.f26290y = tPSmartRefreshLayout;
        this.f26291z = constraintLayout3;
        this.A = textView5;
        this.B = textView6;
        this.H = textView7;
        this.I = textView8;
        this.L = textView9;
        this.M = textView10;
        this.P = textView11;
        this.Q = textView12;
    }

    public abstract void d(@Nullable DailySummaryViewModel dailySummaryViewModel);
}
