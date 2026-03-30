package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySwitchStripDefaultStatesKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TabLayout f30010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f30011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f30012c;

    protected ActivitySwitchStripDefaultStatesKasaStyleBinding(Object obj, View view, int i11, TabLayout tabLayout, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f30010a = tabLayout;
        this.f30011b = viewPager2;
    }
}
