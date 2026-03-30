package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.widget.PowerStripBottomDots;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityStripDetailKasauiBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LayoutDeviceOverheatTipsKasaStyleBinding f29868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f29869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f29870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f29873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f29874g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f29875i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f29876k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29877o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final PowerStripBottomDots f29878p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f29879q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f29880r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f29881s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f29882v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29883w;

    protected ActivityStripDetailKasauiBinding(Object obj, View view, int i11, LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding, CardView cardView, CardView cardView2, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, PowerStripBottomDots powerStripBottomDots, TextView textView, TextView textView2, TextView textView3, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f29868a = layoutDeviceOverheatTipsKasaStyleBinding;
        this.f29869b = cardView;
        this.f29870c = cardView2;
        this.f29871d = frameLayout;
        this.f29872e = frameLayout2;
        this.f29873f = imageView;
        this.f29874g = imageView2;
        this.f29875i = imageView3;
        this.f29876k = imageView4;
        this.f29877o = linearLayout;
        this.f29878p = powerStripBottomDots;
        this.f29879q = textView;
        this.f29880r = textView2;
        this.f29881s = textView3;
        this.f29882v = viewPager2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
