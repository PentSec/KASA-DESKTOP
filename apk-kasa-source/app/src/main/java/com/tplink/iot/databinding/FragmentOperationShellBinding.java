package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.view.ipcamera.play.EasyViewPager;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentOperationShellBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f33637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Guideline f33638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Guideline f33639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final MagicIndicator f33640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f33641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final EasyViewPager f33642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f33643g;

    protected FragmentOperationShellBinding(Object obj, View view, int i11, ImageView imageView, Guideline guideline, Guideline guideline2, MagicIndicator magicIndicator, ImageView imageView2, EasyViewPager easyViewPager) {
        super(obj, view, i11);
        this.f33637a = imageView;
        this.f33638b = guideline;
        this.f33639c = guideline2;
        this.f33640d = magicIndicator;
        this.f33641e = imageView2;
        this.f33642f = easyViewPager;
    }

    public abstract void d(@Nullable MutableLiveData<Boolean> mutableLiveData);
}
