package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentActionNameAndIconCardUiBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f31164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f31165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f31166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CardView f31167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f31168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Guideline f31169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f31170g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f31171i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RecyclerView f31172k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final Toolbar f31173o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f31174p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f31175q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f31176r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f31177s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f31178v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f31179w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f31180x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected ActionSetupViewModel f31181y;

    protected FragmentActionNameAndIconCardUiBinding(Object obj, View view, int i11, TextView textView, CardView cardView, CardView cardView2, CardView cardView3, DrawableEditText drawableEditText, Guideline guideline, ImageView imageView, ConstraintLayout constraintLayout, RecyclerView recyclerView, Toolbar toolbar, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        super(obj, view, i11);
        this.f31164a = textView;
        this.f31165b = cardView;
        this.f31166c = cardView2;
        this.f31167d = cardView3;
        this.f31168e = drawableEditText;
        this.f31169f = guideline;
        this.f31170g = imageView;
        this.f31171i = constraintLayout;
        this.f31172k = recyclerView;
        this.f31173o = toolbar;
        this.f31174p = textView2;
        this.f31175q = textView3;
        this.f31176r = textView4;
        this.f31177s = textView5;
        this.f31178v = textView6;
        this.f31179w = textView7;
        this.f31180x = textView8;
    }

    public abstract void d(@Nullable ActionSetupViewModel actionSetupViewModel);
}
