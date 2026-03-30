package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.DiffuseViewV2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentPowerStripChildPlugBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f33853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DiffuseViewV2 f33854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f33856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f33857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f33858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33859g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f33860i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f33861k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f33862o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f33863p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f33864q;

    protected FragmentPowerStripChildPlugBinding(Object obj, View view, int i11, CardView cardView, DiffuseViewV2 diffuseViewV2, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f33853a = cardView;
        this.f33854b = diffuseViewV2;
        this.f33855c = frameLayout;
        this.f33856d = imageView;
        this.f33857e = imageView2;
        this.f33858f = imageView3;
        this.f33859g = linearLayout;
        this.f33860i = textView;
        this.f33861k = textView2;
        this.f33862o = textView3;
        this.f33863p = textView4;
    }
}
