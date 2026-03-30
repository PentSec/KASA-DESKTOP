package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.widget.PowerStripBottomDots;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentEnergyDataLandBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final PowerStripBottomDots f32771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f32772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f32773c;

    protected FragmentEnergyDataLandBinding(Object obj, View view, int i11, PowerStripBottomDots powerStripBottomDots, TextView textView, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f32771a = powerStripBottomDots;
        this.f32772b = textView;
        this.f32773c = viewPager2;
    }
}
