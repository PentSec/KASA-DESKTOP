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
public abstract class ActivityPowerStripDetailKasauiBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LayoutDeviceOverheatTipsKasaStyleBinding f28810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f28811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f28812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f28815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f28816g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f28817i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f28818k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28819o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f28820p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final PowerStripBottomDots f28821q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f28822r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f28823s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f28824v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28825w;

    protected ActivityPowerStripDetailKasauiBinding(Object obj, View view, int i11, LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding, CardView cardView, CardView cardView2, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, TextView textView, PowerStripBottomDots powerStripBottomDots, TextView textView2, TextView textView3, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f28810a = layoutDeviceOverheatTipsKasaStyleBinding;
        this.f28811b = cardView;
        this.f28812c = cardView2;
        this.f28813d = frameLayout;
        this.f28814e = frameLayout2;
        this.f28815f = imageView;
        this.f28816g = imageView2;
        this.f28817i = imageView3;
        this.f28818k = imageView4;
        this.f28819o = linearLayout;
        this.f28820p = textView;
        this.f28821q = powerStripBottomDots;
        this.f28822r = textView2;
        this.f28823s = textView3;
        this.f28824v = viewPager2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
