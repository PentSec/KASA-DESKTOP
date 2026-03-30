package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devices.lightstrip.widget.AutoLightFeaturePointView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutLightingEffectPresetBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AutoLightFeaturePointView f37499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f37500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f37501c;

    protected LayoutLightingEffectPresetBinding(Object obj, View view, int i11, AutoLightFeaturePointView autoLightFeaturePointView, RelativeLayout relativeLayout, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f37499a = autoLightFeaturePointView;
        this.f37500b = relativeLayout;
        this.f37501c = recyclerView;
    }
}
