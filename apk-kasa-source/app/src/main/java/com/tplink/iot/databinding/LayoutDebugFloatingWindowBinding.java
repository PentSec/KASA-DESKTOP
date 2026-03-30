package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutDebugFloatingWindowBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f37045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f37046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f37047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f37048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f37049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RecyclerView f37050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RecyclerView f37051g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f37052i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f37053k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f37054o;

    protected LayoutDebugFloatingWindowBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, ImageView imageView, ImageView imageView2, ImageView imageView3, RecyclerView recyclerView, RecyclerView recyclerView2, TextView textView) {
        super(obj, view, i11);
        this.f37045a = cardView;
        this.f37046b = cardView2;
        this.f37047c = imageView;
        this.f37048d = imageView2;
        this.f37049e = imageView3;
        this.f37050f = recyclerView;
        this.f37051g = recyclerView2;
        this.f37052i = textView;
    }

    @NonNull
    public static LayoutDebugFloatingWindowBinding d(@NonNull LayoutInflater layoutInflater) {
        return e(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutDebugFloatingWindowBinding e(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutDebugFloatingWindowBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_debug_floating_window, null, false, obj);
    }

    public abstract void f(@Nullable ObservableBoolean observableBoolean);

    public abstract void h(@Nullable ObservableBoolean observableBoolean);
}
