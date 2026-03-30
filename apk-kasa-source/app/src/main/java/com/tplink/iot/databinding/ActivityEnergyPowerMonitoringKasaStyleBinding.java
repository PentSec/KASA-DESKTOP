package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityEnergyPowerMonitoringKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TabLayout f26693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f26694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f26695c;

    protected ActivityEnergyPowerMonitoringKasaStyleBinding(Object obj, View view, int i11, TabLayout tabLayout, View view2, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f26693a = tabLayout;
        this.f26694b = view2;
        this.f26695c = viewPager2;
    }
}
