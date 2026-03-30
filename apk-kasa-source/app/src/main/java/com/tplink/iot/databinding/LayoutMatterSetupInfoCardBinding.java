package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicefeature.matter.viewmodel.MatterSetupCodeViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutMatterSetupInfoCardBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Barrier f37586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f37587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f37588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f37589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f37590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f37591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f37592g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f37593i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f37594k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f37595o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f37596p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f37597q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected MatterSetupCodeViewModel f37598r;

    protected LayoutMatterSetupInfoCardBinding(Object obj, View view, int i11, Barrier barrier, CardView cardView, View view2, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f37586a = barrier;
        this.f37587b = cardView;
        this.f37588c = view2;
        this.f37589d = imageView;
        this.f37590e = imageView2;
        this.f37591f = imageView3;
        this.f37592g = constraintLayout;
        this.f37593i = textView;
        this.f37594k = textView2;
        this.f37595o = textView3;
        this.f37596p = textView4;
        this.f37597q = textView5;
    }

    public abstract void d(@Nullable MatterSetupCodeViewModel matterSetupCodeViewModel);
}
