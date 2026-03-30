package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.dailysummary.viewmodel.DailySummaryViewModel;
import eq.SummaryItem;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemSummaryHomeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f36781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f36783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f36784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CardView f36785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Guideline f36786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f36787g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f36788i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f36789k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f36790o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f36791p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f36792q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f36793r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f36794s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected DailySummaryViewModel f36795v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected SummaryItem f36796w;

    protected ItemSummaryHomeBinding(Object obj, View view, int i11, TextView textView, TextView textView2, TextView textView3, TextView textView4, CardView cardView, Guideline guideline, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        super(obj, view, i11);
        this.f36781a = textView;
        this.f36782b = textView2;
        this.f36783c = textView3;
        this.f36784d = textView4;
        this.f36785e = cardView;
        this.f36786f = guideline;
        this.f36787g = imageView;
        this.f36788i = imageView2;
        this.f36789k = constraintLayout;
        this.f36790o = textView5;
        this.f36791p = textView6;
        this.f36792q = textView7;
        this.f36793r = textView8;
        this.f36794s = textView9;
    }

    public abstract void d(@Nullable SummaryItem summaryItem);

    public abstract void e(@Nullable DailySummaryViewModel dailySummaryViewModel);
}
