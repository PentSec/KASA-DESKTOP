package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentActionNameAndIconBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f31145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f31146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f31147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f31148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Guideline f31149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f31150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f31151g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RecyclerView f31152i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final Toolbar f31153k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f31154o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f31155p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f31156q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f31157r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f31158s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f31159v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f31160w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected ActionSetupViewModel f31161x;

    protected FragmentActionNameAndIconBinding(Object obj, View view, int i11, TextView textView, View view2, View view3, DrawableEditText drawableEditText, Guideline guideline, ImageView imageView, ConstraintLayout constraintLayout, RecyclerView recyclerView, Toolbar toolbar, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        super(obj, view, i11);
        this.f31145a = textView;
        this.f31146b = view2;
        this.f31147c = view3;
        this.f31148d = drawableEditText;
        this.f31149e = guideline;
        this.f31150f = imageView;
        this.f31151g = constraintLayout;
        this.f31152i = recyclerView;
        this.f31153k = toolbar;
        this.f31154o = textView2;
        this.f31155p = textView3;
        this.f31156q = textView4;
        this.f31157r = textView5;
        this.f31158s = textView6;
        this.f31159v = textView7;
        this.f31160w = textView8;
    }
}
