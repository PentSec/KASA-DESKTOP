package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutCameraMenuRefactorBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f36985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f36986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f36987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f36988g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f36989i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f36990k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36991o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36992p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36993q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36994r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36995s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36996v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36997w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36998x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36999y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f37000z;

    protected LayoutCameraMenuRefactorBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f36982a = imageView;
        this.f36983b = imageView2;
        this.f36984c = imageView3;
        this.f36985d = imageView4;
        this.f36986e = linearLayout;
        this.f36987f = textView;
        this.f36988g = textView2;
        this.f36989i = textView3;
    }

    public abstract void d(@Nullable ObservableBoolean observableBoolean);

    public abstract void e(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void f(@Nullable ObservableBoolean observableBoolean);

    public abstract void h(@Nullable ObservableBoolean observableBoolean);

    public abstract void i(@Nullable ObservableBoolean observableBoolean);

    public abstract void j(@Nullable ObservableBoolean observableBoolean);

    public abstract void l(@Nullable ObservableBoolean observableBoolean);

    public abstract void m(@Nullable ObservableBoolean observableBoolean);

    public abstract void o(@Nullable ObservableBoolean observableBoolean);

    public abstract void p(@Nullable ObservableBoolean observableBoolean);
}
