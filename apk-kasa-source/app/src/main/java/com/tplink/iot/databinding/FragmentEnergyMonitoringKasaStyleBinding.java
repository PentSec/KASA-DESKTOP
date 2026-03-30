package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.widget.plug.EnergyMonitoringKasaStyleViewV2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentEnergyMonitoringKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final EnergyMonitoringKasaStyleViewV2 f32823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TabLayout f32825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f32826d;

    protected FragmentEnergyMonitoringKasaStyleBinding(Object obj, View view, int i11, EnergyMonitoringKasaStyleViewV2 energyMonitoringKasaStyleViewV2, ImageView imageView, TabLayout tabLayout, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f32823a = energyMonitoringKasaStyleViewV2;
        this.f32824b = imageView;
        this.f32825c = tabLayout;
        this.f32826d = viewPager2;
    }
}
