package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.widget.PowerStripBottomDots;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentEnergyDataBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final PowerStripBottomDots f32750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f32751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f32752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f32753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f32755f;

    protected FragmentEnergyDataBinding(Object obj, View view, int i11, PowerStripBottomDots powerStripBottomDots, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, TextView textView, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f32750a = powerStripBottomDots;
        this.f32751b = frameLayout;
        this.f32752c = frameLayout2;
        this.f32753d = imageView;
        this.f32754e = textView;
        this.f32755f = viewPager2;
    }
}
