package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySubGOnBoardingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f29888b;

    protected ActivitySubGOnBoardingBinding(Object obj, View view, int i11, FrameLayout frameLayout) {
        super(obj, view, i11);
        this.f29887a = frameLayout;
    }

    public abstract void d(@Nullable SubGViewModel subGViewModel);
}
