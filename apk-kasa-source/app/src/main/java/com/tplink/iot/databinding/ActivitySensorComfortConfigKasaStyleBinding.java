package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySensorComfortConfigKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f29661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f29663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TabLayout f29664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Toolbar f29665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f29666g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f29667i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f29668k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f29669o;

    protected ActivitySensorComfortConfigKasaStyleBinding(Object obj, View view, int i11, LinearLayout linearLayout, TPSwitchCompat tPSwitchCompat, LinearLayout linearLayout2, RelativeLayout relativeLayout, TabLayout tabLayout, Toolbar toolbar, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f29660a = linearLayout;
        this.f29661b = tPSwitchCompat;
        this.f29662c = linearLayout2;
        this.f29663d = relativeLayout;
        this.f29664e = tabLayout;
        this.f29665f = toolbar;
        this.f29666g = textViewPlus;
        this.f29667i = textViewPlus2;
        this.f29668k = textViewPlus3;
        this.f29669o = viewPager2;
    }
}
