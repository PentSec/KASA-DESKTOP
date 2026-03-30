package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libbaseui.base.widget.colorbulb.TitleSelectorView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySelectCategoryV2Binding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TitleSelectorView f29614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f29615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f29618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f29619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f29620g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f29621i;

    protected ActivitySelectCategoryV2Binding(Object obj, View view, int i11, TitleSelectorView titleSelectorView, CardView cardView, RecyclerView recyclerView, FrameLayout frameLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f29614a = titleSelectorView;
        this.f29615b = cardView;
        this.f29616c = recyclerView;
        this.f29617d = frameLayout;
        this.f29618e = textView;
        this.f29619f = textView2;
        this.f29620g = textView3;
        this.f29621i = textView4;
    }
}
