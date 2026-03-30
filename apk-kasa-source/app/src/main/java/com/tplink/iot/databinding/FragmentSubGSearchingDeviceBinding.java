package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.libtpcontrols.TPRippleBackground;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubGSearchingDeviceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f35275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f35277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f35278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f35279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f35280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f35281g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TPRippleBackground f35282i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TPRippleBackground f35283k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f35284o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f35285p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f35286q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f35287r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35288s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected f f35289v;

    protected FragmentSubGSearchingDeviceBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, TPRippleBackground tPRippleBackground, TPRippleBackground tPRippleBackground2, ImageView imageView8, ImageView imageView9, TextView textView, RelativeLayout relativeLayout) {
        super(obj, view, i11);
        this.f35275a = imageView;
        this.f35276b = imageView2;
        this.f35277c = imageView3;
        this.f35278d = imageView4;
        this.f35279e = imageView5;
        this.f35280f = imageView6;
        this.f35281g = imageView7;
        this.f35282i = tPRippleBackground;
        this.f35283k = tPRippleBackground2;
        this.f35284o = imageView8;
        this.f35285p = imageView9;
        this.f35286q = textView;
        this.f35287r = relativeLayout;
    }
}
