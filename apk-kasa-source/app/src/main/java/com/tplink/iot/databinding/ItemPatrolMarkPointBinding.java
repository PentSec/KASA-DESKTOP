package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemPatrolMarkPointBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final MaterialCardView f36471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f36472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f36473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f36474g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f36475i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36476k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected ObservableField<String> f36478p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected ObservableField<String> f36479q;

    protected ItemPatrolMarkPointBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, MaterialCardView materialCardView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f36468a = imageView;
        this.f36469b = imageView2;
        this.f36470c = imageView3;
        this.f36471d = materialCardView;
        this.f36472e = textView;
        this.f36473f = textView2;
        this.f36474g = textView3;
    }

    public abstract void d(@Nullable ObservableBoolean observableBoolean);

    public abstract void e(@Nullable ObservableField<String> observableField);

    public abstract void f(@Nullable View.OnClickListener onClickListener);

    public abstract void h(@Nullable ObservableField<String> observableField);

    public abstract void i(@Nullable ObservableBoolean observableBoolean);
}
