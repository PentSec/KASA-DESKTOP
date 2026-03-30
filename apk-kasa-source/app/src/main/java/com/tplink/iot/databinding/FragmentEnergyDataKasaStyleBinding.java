package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.iot.widget.plug.EnergyChartBottomDots;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentEnergyDataKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final EnergyChartBottomDots f32760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f32761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f32762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f32763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f32764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f32765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f32766g;

    protected FragmentEnergyDataKasaStyleBinding(Object obj, View view, int i11, EnergyChartBottomDots energyChartBottomDots, FrameLayout frameLayout, FrameLayout frameLayout2, RelativeLayout relativeLayout, CircularProgressView circularProgressView, TextView textView, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f32760a = energyChartBottomDots;
        this.f32761b = frameLayout;
        this.f32762c = frameLayout2;
        this.f32763d = relativeLayout;
        this.f32764e = circularProgressView;
        this.f32765f = textView;
        this.f32766g = viewPager2;
    }
}
