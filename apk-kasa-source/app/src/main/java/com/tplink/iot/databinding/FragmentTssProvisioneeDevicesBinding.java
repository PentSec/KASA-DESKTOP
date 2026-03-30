package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentTssProvisioneeDevicesBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f35954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final MagicIndicator f35955b;

    protected FragmentTssProvisioneeDevicesBinding(Object obj, View view, int i11, ViewPager2 viewPager2, MagicIndicator magicIndicator) {
        super(obj, view, i11);
        this.f35954a = viewPager2;
        this.f35955b = magicIndicator;
    }
}
