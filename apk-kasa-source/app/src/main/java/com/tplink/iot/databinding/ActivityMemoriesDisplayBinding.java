package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityMemoriesDisplayBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f28213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Toolbar f28214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppBarLayout f28215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f28216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected MemoriesViewModel f28217e;

    protected ActivityMemoriesDisplayBinding(Object obj, View view, int i11, ViewPager2 viewPager2, Toolbar toolbar, AppBarLayout appBarLayout, TextView textView) {
        super(obj, view, i11);
        this.f28213a = viewPager2;
        this.f28214b = toolbar;
        this.f28215c = appBarLayout;
        this.f28216d = textView;
    }

    public abstract void d(@Nullable MemoriesViewModel memoriesViewModel);
}
