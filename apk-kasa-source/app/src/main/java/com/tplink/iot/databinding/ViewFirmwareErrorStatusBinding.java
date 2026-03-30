package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Barrier;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ViewFirmwareErrorStatusBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Barrier f38673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f38674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f38675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f38677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f38678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f38679g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f38680i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38681k;

    protected ViewFirmwareErrorStatusBinding(Object obj, View view, int i11, Barrier barrier, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f38673a = barrier;
        this.f38674b = imageView;
        this.f38675c = imageView2;
        this.f38676d = linearLayout;
        this.f38677e = textView;
        this.f38678f = textView2;
        this.f38679g = textView3;
    }
}
