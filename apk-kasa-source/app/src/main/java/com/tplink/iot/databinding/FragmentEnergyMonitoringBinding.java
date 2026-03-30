package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.widget.plug.EnergyMonitoringViewV2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentEnergyMonitoringBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final EnergyMonitoringViewV2 f32816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TabLayout f32817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f32818c;

    protected FragmentEnergyMonitoringBinding(Object obj, View view, int i11, EnergyMonitoringViewV2 energyMonitoringViewV2, TabLayout tabLayout, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f32816a = energyMonitoringViewV2;
        this.f32817b = tabLayout;
        this.f32818c = viewPager2;
    }
}
