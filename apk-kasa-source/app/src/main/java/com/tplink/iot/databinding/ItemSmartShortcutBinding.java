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
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemSmartShortcutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f36721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f36722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Guideline f36723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f36724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f36725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f36726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f36727g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f36728i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f36729k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f36730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f36731p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final View f36732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected SmartInfo f36733r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected SmartActionViewModel f36734s;

    protected ItemSmartShortcutBinding(Object obj, View view, int i11, View view2, CardView cardView, Guideline guideline, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, View view3) {
        super(obj, view, i11);
        this.f36721a = view2;
        this.f36722b = cardView;
        this.f36723c = guideline;
        this.f36724d = imageView;
        this.f36725e = imageView2;
        this.f36726f = imageView3;
        this.f36727g = imageView4;
        this.f36728i = constraintLayout;
        this.f36729k = textView;
        this.f36730o = textView2;
        this.f36731p = textView3;
        this.f36732q = view3;
    }

    public abstract void d(@Nullable SmartActionViewModel smartActionViewModel);

    public abstract void e(@Nullable SmartInfo smartInfo);
}
