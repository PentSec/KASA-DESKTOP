package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityEnergyPowerMonitoringBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TabLayout f26686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f26687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f26688c;

    protected ActivityEnergyPowerMonitoringBinding(Object obj, View view, int i11, TabLayout tabLayout, View view2, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f26686a = tabLayout;
        this.f26687b = view2;
        this.f26688c = viewPager2;
    }
}
