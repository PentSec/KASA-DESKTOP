package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.dailysummary.viewmodel.SummaryHistoryViewModel;
import eq.SummaryItem;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemSummaryHistoryBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f36762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f36764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f36765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CardView f36766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Guideline f36767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f36768g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f36769i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f36770k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final CardView f36771o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f36772p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f36773q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f36774r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f36775s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f36776v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected SummaryHistoryViewModel f36777w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected SummaryItem f36778x;

    protected ItemSummaryHistoryBinding(Object obj, View view, int i11, TextView textView, TextView textView2, TextView textView3, TextView textView4, CardView cardView, Guideline guideline, ImageView imageView, ImageView imageView2, ImageView imageView3, CardView cardView2, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        super(obj, view, i11);
        this.f36762a = textView;
        this.f36763b = textView2;
        this.f36764c = textView3;
        this.f36765d = textView4;
        this.f36766e = cardView;
        this.f36767f = guideline;
        this.f36768g = imageView;
        this.f36769i = imageView2;
        this.f36770k = imageView3;
        this.f36771o = cardView2;
        this.f36772p = textView5;
        this.f36773q = textView6;
        this.f36774r = textView7;
        this.f36775s = textView8;
        this.f36776v = textView9;
    }

    public abstract void d(@Nullable SummaryItem summaryItem);

    public abstract void e(@Nullable SummaryHistoryViewModel summaryHistoryViewModel);
}
