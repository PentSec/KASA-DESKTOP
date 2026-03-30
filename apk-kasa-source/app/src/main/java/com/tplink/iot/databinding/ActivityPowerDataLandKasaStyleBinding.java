package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPowerDataLandKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f28765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TabLayout f28766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f28767c;

    protected ActivityPowerDataLandKasaStyleBinding(Object obj, View view, int i11, ImageView imageView, TabLayout tabLayout, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f28765a = imageView;
        this.f28766b = tabLayout;
        this.f28767c = viewPager2;
    }
}
