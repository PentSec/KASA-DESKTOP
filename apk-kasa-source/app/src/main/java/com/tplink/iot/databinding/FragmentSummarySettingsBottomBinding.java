package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSummarySettingsBottomBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;

    @Bindable
    protected View.OnClickListener P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f35577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f35579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f35580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f35581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f35582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f35583g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final View f35584i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final View f35585k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final Guideline f35586o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final Guideline f35587p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f35588q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f35589r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f35590s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f35591v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f35592w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f35593x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f35594y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f35595z;

    protected FragmentSummarySettingsBottomBinding(Object obj, View view, int i11, TextView textView, ImageView imageView, View view2, View view3, View view4, View view5, View view6, View view7, View view8, Guideline guideline, Guideline guideline2, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout, SwitchCompat switchCompat, SwitchCompat switchCompat2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10) {
        super(obj, view, i11);
        this.f35577a = textView;
        this.f35578b = imageView;
        this.f35579c = view2;
        this.f35580d = view3;
        this.f35581e = view4;
        this.f35582f = view5;
        this.f35583g = view6;
        this.f35584i = view7;
        this.f35585k = view8;
        this.f35586o = guideline;
        this.f35587p = guideline2;
        this.f35588q = imageView2;
        this.f35589r = imageView3;
        this.f35590s = constraintLayout;
        this.f35591v = switchCompat;
        this.f35592w = switchCompat2;
        this.f35593x = textView2;
        this.f35594y = textView3;
        this.f35595z = textView4;
        this.A = textView5;
        this.B = textView6;
        this.H = textView7;
        this.I = textView8;
        this.L = textView9;
        this.M = textView10;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
