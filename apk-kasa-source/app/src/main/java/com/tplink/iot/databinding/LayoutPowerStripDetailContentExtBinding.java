package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripDetailViewModel;
import com.tplink.iot.widget.PowerStripBottomDots;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutPowerStripDetailContentExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final PowerStripBottomDots f37718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f37719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected PowerStripDetailViewModel f37721d;

    protected LayoutPowerStripDetailContentExtBinding(Object obj, View view, int i11, PowerStripBottomDots powerStripBottomDots, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f37718a = powerStripBottomDots;
        this.f37719b = viewPager2;
    }
}
