package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentAclAuthConfirmBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f31088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CheckBox f31089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f31090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f31091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f31092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f31093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31094g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected LiveData<Boolean> f31095i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f31096k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f31097o;

    protected FragmentAclAuthConfirmBinding(Object obj, View view, int i11, Button button, CheckBox checkBox, NestedScrollView nestedScrollView, ImageView imageView, ImageView imageView2, TextView textView) {
        super(obj, view, i11);
        this.f31088a = button;
        this.f31089b = checkBox;
        this.f31090c = nestedScrollView;
        this.f31091d = imageView;
        this.f31092e = imageView2;
        this.f31093f = textView;
    }

    public abstract void d(@Nullable ObservableBoolean observableBoolean);

    public abstract void e(@Nullable LiveData<Boolean> liveData);

    public abstract void f(@Nullable ObservableBoolean observableBoolean);
}
